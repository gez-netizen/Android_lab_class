package com.example.javaandroidapp;

import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import org.osmdroid.api.IMapController;
import org.osmdroid.config.Configuration;
import org.osmdroid.events.MapEventsReceiver;
import org.osmdroid.tileprovider.tilesource.TileSourceFactory;
import org.osmdroid.util.GeoPoint;
import org.osmdroid.views.MapView;
import org.osmdroid.views.overlay.MapEventsOverlay;
import org.osmdroid.views.overlay.Marker;
import org.osmdroid.views.overlay.mylocation.GpsMyLocationProvider;
import org.osmdroid.views.overlay.mylocation.MyLocationNewOverlay;

import java.util.Locale;

/**
 * Interactive mobile map screen powered by OpenStreetMap (osmdroid).
 * Supports panning/zooming, preset location pins, tap-to-mark, and GPS My Location.
 */
public class MainActivity extends AppCompatActivity {

    private static final int LOCATION_PERMISSION_REQUEST = 1001;
    private static final GeoPoint JIMMA = new GeoPoint(7.6734, 36.8344);
    private static final GeoPoint ADDIS_ABABA = new GeoPoint(9.0320, 38.7469);

    private MapView mapView;
    private IMapController mapController;
    private TextView tvCoordinates;
    private Marker activeMarker;
    private MyLocationNewOverlay myLocationOverlay;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Required by osmdroid before inflating MapView so tile requests carry a valid User-Agent.
        Configuration.getInstance().load(
                getApplicationContext(),
                getSharedPreferences("osmdroid", MODE_PRIVATE)
        );
        Configuration.getInstance().setUserAgentValue(getPackageName());

        setContentView(R.layout.activity_main);

        tvCoordinates = findViewById(R.id.tvCoordinates);
        mapView = findViewById(R.id.mapView);
        mapView.setTileSource(TileSourceFactory.MAPNIK);
        mapView.setMultiTouchControls(true);

        mapController = mapView.getController();
        mapController.setZoom(14.5);
        focusLocation(JIMMA, "Jimma, Ethiopia");

        mapView.getOverlays().add(new MapEventsOverlay(new MapEventsReceiver() {
            @Override
            public boolean singleTapConfirmedHelper(GeoPoint p) {
                focusLocation(p, "Selected Pin");
                return true;
            }

            @Override
            public boolean longPressHelper(GeoPoint p) {
                return false;
            }
        }));

        Button btnJimma = findViewById(R.id.btnJimma);
        Button btnAddis = findViewById(R.id.btnAddis);
        Button btnMyLocation = findViewById(R.id.btnMyLocation);

        btnJimma.setOnClickListener(v -> focusLocation(JIMMA, "Jimma, Ethiopia"));
        btnAddis.setOnClickListener(v -> focusLocation(ADDIS_ABABA, "Addis Ababa, Ethiopia"));
        btnMyLocation.setOnClickListener(v -> centerOnMyLocation());
    }

    private void focusLocation(GeoPoint point, String title) {
        mapController.animateTo(point);
        if (activeMarker != null) {
            mapView.getOverlays().remove(activeMarker);
        }
        activeMarker = new Marker(mapView);
        activeMarker.setPosition(point);
        activeMarker.setAnchor(Marker.ANCHOR_CENTER, Marker.ANCHOR_BOTTOM);
        activeMarker.setTitle(title);
        activeMarker.setSnippet(String.format(
                Locale.US, "Lat: %.4f, Lon: %.4f", point.getLatitude(), point.getLongitude()));
        mapView.getOverlays().add(activeMarker);
        activeMarker.showInfoWindow();
        mapView.invalidate();

        tvCoordinates.setText(String.format(
                Locale.US, "%s (%.4f, %.4f)", title, point.getLatitude(), point.getLongitude()));
    }

    private void centerOnMyLocation() {
        if (!hasLocationPermission()) {
            ActivityCompat.requestPermissions(
                    this,
                    new String[]{
                            Manifest.permission.ACCESS_FINE_LOCATION,
                            Manifest.permission.ACCESS_COARSE_LOCATION
                    },
                    LOCATION_PERMISSION_REQUEST
            );
            return;
        }

        if (myLocationOverlay == null) {
            myLocationOverlay = new MyLocationNewOverlay(new GpsMyLocationProvider(this), mapView);
            myLocationOverlay.enableMyLocation();
            mapView.getOverlays().add(myLocationOverlay);
        }
        myLocationOverlay.enableFollowLocation();
        GeoPoint current = myLocationOverlay.getMyLocation();
        if (current != null) {
            focusLocation(current, "My Location");
        } else {
            Toast.makeText(this, "Waiting for GPS location...", Toast.LENGTH_SHORT).show();
            myLocationOverlay.runOnFirstFix(() -> runOnUiThread(() -> {
                GeoPoint fix = myLocationOverlay.getMyLocation();
                if (fix != null) {
                    focusLocation(fix, "My Location");
                }
            }));
        }
    }

    private boolean hasLocationPermission() {
        return ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION)
                == PackageManager.PERMISSION_GRANTED
                || ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION)
                == PackageManager.PERMISSION_GRANTED;
    }

    @Override
    public void onRequestPermissionsResult(
            int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == LOCATION_PERMISSION_REQUEST) {
            if (hasLocationPermission()) {
                centerOnMyLocation();
            } else {
                Toast.makeText(this, "Location permission denied", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (mapView != null) {
            mapView.onResume();
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (mapView != null) {
            mapView.onPause();
        }
    }
}
