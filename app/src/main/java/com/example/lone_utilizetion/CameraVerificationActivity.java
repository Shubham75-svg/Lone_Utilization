package com.example.lone_utilizetion;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.content.FileProvider;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class CameraVerificationActivity extends AppCompatActivity {

    private static final int CAMERA_PERMISSION_REQUEST = 100;
    private static final int CAMERA_CAPTURE_REQUEST = 101;
    private static final int LOCATION_PERMISSION_REQUEST = 102;

    private Button btnCapturePhoto, btnSimulateOffline;
    private TextView tvLocationStatus, tvTimeStatus;
    private FrameLayout cameraPreviewContainer;

    private LocationManager locationManager;
    private LocationListener locationListener;
    private String currentPhotoPath;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera_verification);

        initializeViews();
        setupClickListeners();
        updateTime();
        requestPermissions();

        Toast.makeText(this, "Camera verification started", Toast.LENGTH_SHORT).show();
    }

    private void initializeViews() {
        btnCapturePhoto = findViewById(R.id.btnCapturePhoto);
        btnSimulateOffline = findViewById(R.id.btnSimulateOffline);
        tvLocationStatus = findViewById(R.id.tvLocationStatus);
        tvTimeStatus = findViewById(R.id.tvTimeStatus);
        cameraPreviewContainer = findViewById(R.id.cameraPreviewContainer);
    }

    private void setupClickListeners() {
        btnCapturePhoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dispatchTakePictureIntent();
            }
        });

        btnSimulateOffline.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simulateOfflineVerification();
            }
        });
    }

    private void requestPermissions() {
        // Check camera permission
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.CAMERA)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.CAMERA},
                    CAMERA_PERMISSION_REQUEST);
        } else {
            // Camera permission already granted
            setupLocationTracking();
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (requestCode == CAMERA_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                setupLocationTracking();
            } else {
                Toast.makeText(this, "Camera permission is required for asset verification",
                        Toast.LENGTH_LONG).show();
                finish();
            }
        } else if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                startLocationTracking();
            } else {
                tvLocationStatus.setText("📍 Location: Permission denied");
            }
        }
    }

    private void setupLocationTracking() {
        // Check location permission
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    LOCATION_PERMISSION_REQUEST);
        } else {
            startLocationTracking();
        }
    }

    private void startLocationTracking() {
        locationManager = (LocationManager) getSystemService(LOCATION_SERVICE);
        locationListener = new LocationListener() {
            @Override
            public void onLocationChanged(Location location) {
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                tvLocationStatus.setText(String.format("📍 Location: %.4f, %.4f", latitude, longitude));
            }

            @Override
            public void onStatusChanged(String provider, int status, Bundle extras) {}

            @Override
            public void onProviderEnabled(String provider) {}

            @Override
            public void onProviderDisabled(String provider) {}
        };

        try {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                    == PackageManager.PERMISSION_GRANTED) {
                locationManager.requestLocationUpdates(LocationManager.GPS_PROVIDER,
                        1000, 1, locationListener);

                // Get last known location
                Location lastLocation = locationManager.getLastKnownLocation(LocationManager.GPS_PROVIDER);
                if (lastLocation != null) {
                    double latitude = lastLocation.getLatitude();
                    double longitude = lastLocation.getLongitude();
                    tvLocationStatus.setText(String.format("📍 Location: %.4f, %.4f", latitude, longitude));
                }
            }
        } catch (SecurityException e) {
            e.printStackTrace();
            tvLocationStatus.setText("📍 Location: Error");
        }
    }

    private void updateTime() {
        SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss", Locale.getDefault());
        String currentTime = sdf.format(new Date());
        tvTimeStatus.setText("🕒 Time: " + currentTime);
    }

    private void dispatchTakePictureIntent() {
        Intent takePictureIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);

        // Ensure there's a camera activity to handle the intent
        if (takePictureIntent.resolveActivity(getPackageManager()) != null) {
            // Create the File where the photo should go
            File photoFile = null;
            try {
                photoFile = createImageFile();
            } catch (IOException ex) {
                Toast.makeText(this, "Error creating image file", Toast.LENGTH_SHORT).show();
                return;
            }

            // Continue only if the File was successfully created
            if (photoFile != null) {
                Uri photoURI = FileProvider.getUriForFile(this,
                        "com.example.lone_utilizetion.fileprovider",
                        photoFile);
                takePictureIntent.putExtra(MediaStore.EXTRA_OUTPUT, photoURI);
                startActivityForResult(takePictureIntent, CAMERA_CAPTURE_REQUEST);
            }
        } else {
            Toast.makeText(this, "No camera app found", Toast.LENGTH_SHORT).show();
        }
    }

    private File createImageFile() throws IOException {
        // Create an image file name
        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault()).format(new Date());
        String imageFileName = "ASSET_VERIFICATION_" + timeStamp + "_";
        File storageDir = getExternalFilesDir(Environment.DIRECTORY_PICTURES);

        File image = File.createTempFile(
                imageFileName,  /* prefix */
                ".jpg",         /* suffix */
                storageDir      /* directory */
        );

        // Save a file: path for use with ACTION_VIEW intents
        currentPhotoPath = image.getAbsolutePath();
        return image;
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == CAMERA_CAPTURE_REQUEST && resultCode == RESULT_OK) {
            // Photo captured successfully
            Toast.makeText(this, "Asset photo captured successfully!", Toast.LENGTH_SHORT).show();

            // Navigate to verification success
            Intent successIntent = new Intent(this, VerificationSuccessActivity.class);
            successIntent.putExtra("photo_path", currentPhotoPath);
            successIntent.putExtra("verification_time", new Date().toString());
            startActivity(successIntent);
            finish();
        } else if (resultCode == RESULT_CANCELED) {
            Toast.makeText(this, "Photo capture cancelled", Toast.LENGTH_SHORT).show();
        }
    }

    private void simulateOfflineVerification() {
        Toast.makeText(this, "Offline verification mode activated", Toast.LENGTH_SHORT).show();

        // Simulate offline data collection
        new android.os.Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent successIntent = new Intent(CameraVerificationActivity.this,
                        VerificationSuccessActivity.class);
                successIntent.putExtra("offline_mode", true);
                successIntent.putExtra("verification_time", new Date().toString());
                startActivity(successIntent);
                finish();
            }
        }, 2000);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Stop location updates to save battery
        if (locationManager != null && locationListener != null) {
            locationManager.removeUpdates(locationListener);
        }
    }
}