package com.arindam.aifarmerassistant.location;

import android.Manifest;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.pm.PackageManager;

import androidx.core.app.ActivityCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.Priority;

public class LocationHelper {

    public interface LocationCallback {
        void onLocationReceived(double latitude, double longitude);
        void onFailure(String message);
    }

    private final Activity activity;
    private final FusedLocationProviderClient fusedLocationClient;

    public LocationHelper(Activity activity) {
        this.activity = activity;
        fusedLocationClient =
                LocationServices.getFusedLocationProviderClient(activity);
    }

    @SuppressLint("MissingPermission")
    public void getCurrentLocation(LocationCallback callback) {

        if (ActivityCompat.checkSelfPermission(
                activity,
                Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {

            callback.onFailure("Location permission not granted");
            return;
        }

        fusedLocationClient.getLastLocation()
                .addOnSuccessListener(location -> {

                    if (location != null) {

                        callback.onLocationReceived(
                                location.getLatitude(),
                                location.getLongitude());

                    } else {

                        fusedLocationClient.getCurrentLocation(
                                        Priority.PRIORITY_HIGH_ACCURACY,
                                        null)
                                .addOnSuccessListener(newLocation -> {

                                    if (newLocation != null) {

                                        callback.onLocationReceived(
                                                newLocation.getLatitude(),
                                                newLocation.getLongitude());

                                    } else {

                                        callback.onFailure(
                                                "Unable to get location");

                                    }

                                })
                                .addOnFailureListener(e ->
                                        callback.onFailure(e.getMessage()));

                    }

                })
                .addOnFailureListener(e ->
                        callback.onFailure(e.getMessage()));
    }
}