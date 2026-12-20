package com.example.campusconnect;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.core.app.ActivityCompat;
import androidx.core.app.NotificationCompat;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;

public class HomeFragment extends Fragment {
    @Override public View onCreateView(LayoutInflater inf, ViewGroup c, Bundle b) {
        View v = inf.inflate(R.layout.fragment_home, c, false);
        Button btn = v.findViewById(R.id.btnNotice);
        btn.setOnClickListener(x -> {
            String ch = "campus";
            NotificationManager nm = requireContext().getSystemService(NotificationManager.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) nm.createNotificationChannel(new NotificationChannel(ch, "Campus", NotificationManager.IMPORTANCE_DEFAULT));
            NotificationCompat.Builder nb = new NotificationCompat.Builder(requireContext(), ch).setSmallIcon(android.R.drawable.ic_dialog_info).setContentTitle("Notice Board").setContentText("Admissions Open - Fall 2026! Apply Now at NUP Islamabad.").setPriority(NotificationCompat.PRIORITY_DEFAULT);
            if (ActivityCompat.checkSelfPermission(requireContext(), android.Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED || Build.VERSION.SDK_INT < 33) NotificationManagerCompat.from(requireContext()).notify(1, nb.build());
        });
        return v;
    }
}