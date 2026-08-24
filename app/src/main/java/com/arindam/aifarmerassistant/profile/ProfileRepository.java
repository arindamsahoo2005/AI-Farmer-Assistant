package com.arindam.aifarmerassistant.profile;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class ProfileRepository {

    private final FirebaseFirestore db;
    private final FirebaseAuth auth;

    public ProfileRepository() {
        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();
    }

    public FirebaseFirestore getFirestore() {
        return db;
    }

    public String getCurrentUid() {

        if (auth.getCurrentUser() != null) {
            return auth.getCurrentUser().getUid();
        }

        return null;
    }

    public DocumentReference getProfileReference() {

        String uid = getCurrentUid();

        if (uid == null) {
            return null;
        }

        return db.collection("farmers")
                .document(uid)
                .collection("profile")
                .document("details");
    }
}