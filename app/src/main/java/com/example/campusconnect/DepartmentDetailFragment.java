package com.example.campusconnect;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;

public class DepartmentDetailFragment extends Fragment {
    @Override public View onCreateView(LayoutInflater inf, ViewGroup c, Bundle b) {
        View v = inf.inflate(R.layout.fragment_department_detail, c, false);
        Bundle a = getArguments();
        ((TextView)v.findViewById(R.id.txtDeptName)).setText(a.getString("name"));
        ((TextView)v.findViewById(R.id.txtHod)).setText("HOD: " + a.getString("hod"));
        ((TextView)v.findViewById(R.id.txtRoom)).setText("Room: " + a.getString("room"));
        ((TextView)v.findViewById(R.id.txtPhone)).setText("Phone: " + a.getString("phone"));
        ((TextView)v.findViewById(R.id.txtProgs)).setText("Programmes:\n" + a.getString("progs"));
        v.findViewById(R.id.btnCall).setOnClickListener(x -> { Intent i = new Intent(Intent.ACTION_DIAL, Uri.parse("tel:" + a.getString("phone"))); startActivity(i); });
        v.findViewById(R.id.btnWebsite).setOnClickListener(x -> { Intent i = new Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=" + a.getString("name") + " National University of Pakistan")); startActivity(i); });
        v.findViewById(R.id.btnBack).setOnClickListener(x -> requireActivity().getSupportFragmentManager().popBackStack());
        return v;
    }
}