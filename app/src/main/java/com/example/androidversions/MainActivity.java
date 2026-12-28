package com.example.androidversions;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private final List<AndroidVersion> versionList = new ArrayList<>();
    private AndroidVersionAdapter adapter;
    private boolean sortByNameAsc = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        RecyclerView recyclerView = findViewById(R.id.recyclerVersions);
        MaterialButton btnSort = findViewById(R.id.btnSort);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        seedVersions();

        adapter = new AndroidVersionAdapter(new ArrayList<>(versionList), item -> {
            String msg = getString(R.string.selected_format, item.getCodeName(), item.getVersion());
            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
        });
        recyclerView.setAdapter(adapter);

        btnSort.setOnClickListener(v -> {
            List<AndroidVersion> sorted = new ArrayList<>(versionList);
            if (sortByNameAsc) {
                Collections.sort(sorted, Comparator.comparing(AndroidVersion::getCodeName, String.CASE_INSENSITIVE_ORDER));
                btnSort.setText("Sorted: A-Z (Tap for Version Desc)");
            } else {
                Collections.sort(sorted, (a, b) -> Double.compare(parseMajorVersion(b.getVersion()), parseMajorVersion(a.getVersion())));
                btnSort.setText("Sorted: Version Desc (Tap for A-Z)");
            }
            sortByNameAsc = !sortByNameAsc;
            adapter.updateData(sorted);
        });
    }

    private void seedVersions() {
        versionList.add(new AndroidVersion(R.drawable.ver_donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.ver_eclair, "Éclair", "2.0-2.1"));
        versionList.add(new AndroidVersion(R.drawable.ver_froyo, "Froyo", "2.2-2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.ver_gingerbread, "Gingerbread", "2.3-2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.ver_honeycomb, "Honeycomb", "3.0-3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ver_ics, "Ice Cream Sandwich", "4.0-4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.ver_jellybean, "Jelly Bean", "4.1-4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.ver_kitkat, "KitKat", "4.4-4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.ver_lollipop, "Lollipop", "5.0-5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.ver_marshmallow, "Marshmallow", "6.0-6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.ver_nougat, "Nougat", "7.0-7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.ver_oreo, "Oreo", "8.0-8.1"));
    }

    private double parseMajorVersion(String versionRange) {
        try {
            String firstPart = versionRange.split("-")[0].trim();
            String[] parts = firstPart.split("\\.");
            if (parts.length >= 2) {
                return Double.parseDouble(parts[0] + "." + parts[1]);
            }
            return Double.parseDouble(firstPart);
        } catch (Exception e) {
            return 0.0;
        }
    }
}