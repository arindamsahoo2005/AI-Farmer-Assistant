package com.arindam.aifarmerassistant.farm;

import com.arindam.aifarmerassistant.BaseActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.animation.AnimationUtils;
import android.view.animation.LayoutAnimationController;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.arindam.aifarmerassistant.R;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class FarmListActivity extends BaseActivity {

    private RecyclerView recyclerView;

    private FloatingActionButton fabAddFarm;

    private List<FarmModel> farmList;

    private FarmAdapter adapter;

    private FirebaseFirestore db;

    private FirebaseAuth auth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_farm_list);

        setTitle("My Farms");

        recyclerView = findViewById(R.id.recyclerViewFarms);
        fabAddFarm = findViewById(R.id.fabAddFarm);

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        farmList = new ArrayList<>();

        adapter = new FarmAdapter(farmList, new FarmClickListener() {

            @Override
            public void onFarmClick(FarmModel farm) {

                Intent intent =
                        new Intent(FarmListActivity.this,
                                FarmDetailsActivity.class);

                intent.putExtra("farmId", farm.getId());

                startActivity(intent);
            }

            @Override
            public void onEditClick(FarmModel farm) {

                Intent intent =
                        new Intent(FarmListActivity.this,
                                AddFarmActivity.class);

                intent.putExtra("mode", "edit");
                intent.putExtra("farmId", farm.getId());

                startActivity(intent);
            }

            @Override
            public void onDeleteClick(FarmModel farm) {

                deleteFarm(farm);

            }

        });

        recyclerView.setLayoutManager(
                new LinearLayoutManager(this));

        LayoutAnimationController controller =
                new LayoutAnimationController(
                        AnimationUtils.loadAnimation(this, R.anim.item_animation),
                        0.10f);
        recyclerView.setLayoutAnimation(controller);
        recyclerView.setItemAnimator(new androidx.recyclerview.widget.DefaultItemAnimator());
        recyclerView.setAdapter(adapter);

        fabAddFarm.setOnClickListener(v ->

                startActivity(
                        new Intent(
                                FarmListActivity.this,
                                AddFarmActivity.class
                        ))

        );

    }
    @Override
    protected void onResume() {
        super.onResume();

        loadFarms();
    }
    private void deleteFarm(FarmModel farm) {

        new androidx.appcompat.app.AlertDialog.Builder(this)

                .setTitle("Delete Farm")

                .setMessage("Are you sure you want to delete this farm?")

                .setPositiveButton("Delete", (dialog, which) -> {

                    String uid = auth.getCurrentUser().getUid();

                    db.collection("farmers")
                            .document(uid)
                            .collection("farms")
                            .document(farm.getId())
                            .delete()
                            .addOnSuccessListener(unused -> {

                                android.widget.Toast.makeText(
                                        this,
                                        "Farm Deleted",
                                        android.widget.Toast.LENGTH_SHORT
                                ).show();

                                loadFarms();

                            });

                })

                .setNegativeButton("Cancel", null)

                .show();

    }
    private void loadFarms() {

        if (auth.getCurrentUser() == null) {
            return;
        }

        String uid = auth.getCurrentUser().getUid();

        db.collection("farmers")
                .document(uid)
                .collection("farms")
                .get()
                .addOnSuccessListener(queryDocumentSnapshots -> {

                    farmList.clear();

                    for (QueryDocumentSnapshot document :
                            queryDocumentSnapshots) {

                        FarmModel farm =
                                document.toObject(FarmModel.class);

                        farm.setId(document.getId());

                        farmList.add(farm);
                    }

                    adapter.notifyDataSetChanged();
                    recyclerView.scheduleLayoutAnimation();

                })
                .addOnFailureListener(e -> {

                    android.widget.Toast.makeText(
                            FarmListActivity.this,
                            e.getMessage(),
                            android.widget.Toast.LENGTH_LONG
                    ).show();

                });

    }

}