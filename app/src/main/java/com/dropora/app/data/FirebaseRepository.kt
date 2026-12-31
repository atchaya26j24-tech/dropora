package com.dropora.app.data

import com.dropora.app.model.DropItem
import com.dropora.app.model.MaterialAllocation
import com.dropora.app.model.ReliefRequest
import com.dropora.app.model.ReliefResource
import com.dropora.app.model.RequestStatus
import com.dropora.app.model.UserRole
import com.dropora.app.model.Volunteer
import com.dropora.app.ui.UserProfile
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

/**
 * Central Firebase repository connecting Dropora features to
 * Firebase Authentication and Cloud Firestore.
 */
object FirebaseRepository {

    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }
    private val db: FirebaseFirestore by lazy { FirebaseFirestore.getInstance() }

    private const val USERS = "users"
    private const val DROPS = "drops"
    private const val RELIEF_REQUESTS = "relief_requests"
    private const val RELIEF_RESOURCES = "relief_resources"
    private const val VOLUNTEERS = "volunteers"
    private const val ALLOCATIONS = "allocations"
    private const val DELIVERY_HISTORY = "delivery_history"

    val currentUserId: String?
        get() = auth.currentUser?.uid

    // ---- Authentication ----

    fun signIn(
        email: String,
        password: String,
        onResult: (Result<String>) -> Unit
    ) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                onResult(Result.success(result.user?.uid.orEmpty()))
            }
            .addOnFailureListener { error ->
                onResult(Result.failure(error))
            }
    }

    fun signUp(
        name: String,
        email: String,
        password: String,
        role: UserRole,
        onResult: (Result<String>) -> Unit
    ) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid.orEmpty()
                if (uid.isNotEmpty()) {
                    saveUserProfile(
                        uid,
                        UserProfile(name = name, email = email, role = role)
                    )
                }
                onResult(Result.success(uid))
            }
            .addOnFailureListener { error ->
                onResult(Result.failure(error))
            }
    }

    fun sendPasswordReset(
        email: String,
        onResult: (Result<Unit>) -> Unit
    ) {
        auth.sendPasswordResetEmail(email)
            .addOnSuccessListener { onResult(Result.success(Unit)) }
            .addOnFailureListener { error -> onResult(Result.failure(error)) }
    }

    fun signOut() {
        auth.signOut()
    }

    // ---- User Profiles ----

    fun saveUserProfile(uid: String, profile: UserProfile) {
        val data = hashMapOf(
            "name" to profile.name,
            "email" to profile.email,
            "phone" to profile.phone,
            "bio" to profile.bio,
            "role" to profile.role.name
        )
        db.collection(USERS).document(uid).set(data)
    }

    // ---- Drops ----

    fun saveDrop(item: DropItem) {
        val data = hashMapOf(
            "id" to item.id,
            "title" to item.title,
            "content" to item.content,
            "type" to item.type.name,
            "timestamp" to item.timestamp
        )
        db.collection(DROPS).document(item.id.toString()).set(data)
    }

    fun deleteDrop(id: Long) {
        db.collection(DROPS).document(id.toString()).delete()
    }

    // ---- Relief Requests ----

    fun submitReliefRequest(request: ReliefRequest) {
        val data = hashMapOf(
            "id" to request.id,
            "requesterName" to request.requesterName,
            "phone" to request.phone,
            "location" to request.location,
            "category" to request.category,
            "urgency" to request.urgency,
            "details" to request.details,
            "status" to request.status.name
        )
        db.collection(RELIEF_REQUESTS).document(request.id.toString()).set(data)
    }

    fun updateReliefRequestStatus(id: Long, status: RequestStatus) {
        db.collection(RELIEF_REQUESTS).document(id.toString()).update("status", status.name)
    }

    // ---- Relief Resources ----

    fun saveReliefResource(resource: ReliefResource) {
        val data = hashMapOf(
            "id" to resource.id,
            "name" to resource.name,
            "category" to resource.category,
            "quantity" to resource.quantity,
            "unit" to resource.unit,
            "location" to resource.location
        )
        db.collection(RELIEF_RESOURCES).document(resource.id.toString()).set(data)
    }

    // ---- Volunteers ----

    fun saveVolunteer(volunteer: Volunteer) {
        val data = hashMapOf(
            "id" to volunteer.id,
            "name" to volunteer.name,
            "phone" to volunteer.phone,
            "zone" to volunteer.zone,
            "available" to volunteer.available
        )
        db.collection(VOLUNTEERS).document(volunteer.id.toString()).set(data)
    }

    // ---- Material Allocations ----

    fun saveAllocation(allocation: MaterialAllocation) {
        val data = hashMapOf(
            "id" to allocation.id,
            "resourceName" to allocation.resourceName,
            "quantity" to allocation.quantity,
            "unit" to allocation.unit,
            "assignedTo" to allocation.assignedTo,
            "destination" to allocation.destination,
            "status" to allocation.status.name
        )
        db.collection(ALLOCATIONS).document(allocation.id.toString()).set(data)
    }

    // ---- Delivery History ----

    fun logDeliveryHistory(
        deliveryId: String,
        destination: String,
        items: String,
        volunteer: String,
        date: String,
        status: String
    ) {
        val data = hashMapOf(
            "id" to deliveryId,
            "destination" to destination,
            "items" to items,
            "volunteer" to volunteer,
            "date" to date,
            "status" to status
        )
        db.collection(DELIVERY_HISTORY).document(deliveryId).set(data)
    }
}
