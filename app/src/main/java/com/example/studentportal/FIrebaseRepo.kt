package com.example.studentportal



import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.storage.FirebaseStorage
import kotlinx.coroutines.tasks.await
import java.util.*

class FirebaseRepository {

    private val db = FirebaseFirestore.getInstance()
    private val storage = FirebaseStorage.getInstance().reference

    suspend fun uploadItem(item: LostItem, imageBytes: ByteArray): Boolean {
        val imageRef = storage.child("lost_items/${UUID.randomUUID()}.jpg")
        imageRef.putBytes(imageBytes).await()
        val imageUrl = imageRef.downloadUrl.await().toString()

        val newItem = item.copy(
            id = db.collection("lost_items").document().id,
            imageUrl = imageUrl
        )

        db.collection("lost_items").document(newItem.id).set(newItem).await()
        return true
    }

    suspend fun getLostItems(): List<LostItem> {
        val snapshot = db.collection("lost_items").get().await()
        return snapshot.toObjects(LostItem::class.java)
    }

    suspend fun claimItem(itemId: String, studentName: String) {
        db.collection("lost_items").document(itemId)
            .update("claimed", true, "claimedBy", studentName).await()
    }
}
