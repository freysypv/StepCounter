package com.example.shared.data

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.ListenerRegistration
import com.example.shared.model.FitnessData
import com.google.firebase.Timestamp
import com.google.firebase.firestore.SetOptions

class FirebaseRepository(
    private val database: FirebaseFirestore = FirebaseFirestore.getInstance()

) {
    private val fitnessDocument = database
        .collection(FirestoreConstant.FITNESS_COLLECTION)
        .document(FirestoreConstant.DEMO_USER_DOCUMENT)

    fun listenToFitnessData(
        onDataChanged: (FitnessData) -> Unit,
        onError: (Exception) -> Unit = {}

    ): ListenerRegistration {
        // Fun to listen to the fitness data
        return fitnessDocument.addSnapshotListener { snapshot, exception ->
            if (exception != null) {
                onError(exception)
                return@addSnapshotListener
            }

            if (snapshot == null || !snapshot.exists()) {
                return@addSnapshotListener
            }

            val fitnessData = FitnessData(
                dailyGoal = snapshot.getLong(FirestoreConstant.FIELD_DAILY_GOAL) ?: 10000,
                steps = snapshot.getLong(FirestoreConstant.FIELD_STEPS) ?: 0,
                heartRate = snapshot.getLong(FirestoreConstant.FIELD_HEART_RATE) ?: 72
            )

            onDataChanged(fitnessData)
        }

    }

    // function to write the fitness data to the database
    // save fitness data + success and error warning
    fun saveFitnessData(
        fitnessData: FitnessData,
        onSuccess: () -> Unit = {},
        onError: (Exception) -> Unit = {}
    ) {
        val data = mapOf(
            FirestoreConstant.FIELD_DAILY_GOAL to fitnessData.dailyGoal,
            FirestoreConstant.FIELD_STEPS to fitnessData.steps,
            FirestoreConstant.FIELD_HEART_RATE to fitnessData.heartRate,
            FirestoreConstant.FIELD_UPDATED_AT to Timestamp.now()
        )
        fitnessDocument.set(data)
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }
    }
     // fun to update daily-goal
    fun updateDailyGoal(
        dailyGoal: Long,
        onSuccess: () -> Unit = {},
        onError: (Exception) -> Unit = {}
    ){
        val fieldsWithTimestamp = mapOf(
            FirestoreConstant.FIELD_DAILY_GOAL to dailyGoal,
            FirestoreConstant.FIELD_UPDATED_AT to Timestamp.now()
        )
        fitnessDocument
            .set(fieldsWithTimestamp, SetOptions.merge())
            .addOnSuccessListener {
                onSuccess()
            }
            .addOnFailureListener { exception ->
                onError(exception)
            }

    }
}
