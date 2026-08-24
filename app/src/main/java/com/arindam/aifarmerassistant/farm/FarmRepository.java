package com.arindam.aifarmerassistant.farm;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

public class FarmRepository {

    private final FirebaseFirestore firestore;
    private final FirebaseAuth auth;

    public FarmRepository() {

        firestore = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

    }

    public FirebaseFirestore getFirestore() {
        return firestore;
    }

    public String getUid() {

        if (auth.getCurrentUser() == null)
            return null;

        return auth.getCurrentUser().getUid();

    }

}