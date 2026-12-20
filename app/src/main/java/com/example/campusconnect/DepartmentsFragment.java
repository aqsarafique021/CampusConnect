package com.example.campusconnect;
import android.os.Bundle; import android.view.LayoutInflater; import android.view.View; import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
public class DepartmentsFragment extends Fragment {
    @Override public View onCreateView(LayoutInflater inf, ViewGroup c, Bundle b) {
        View v = inf.inflate(R.layout.fragment_departments, c, false);
        MainActivity act = (MainActivity) requireActivity();
        v.findViewById(R.id.btnCS).setOnClickListener(x -> act.openDepartment("Computer Science", "Dr. Ahmed Khan", "Room 101, CS Block", "0511234567", "BS CS\nMS CS\nPhD CS"));
        v.findViewById(R.id.btnPhysics).setOnClickListener(x -> act.openDepartment("Physics", "Dr. Sara Ali", "Room 201, Science Block", "0511234568", "BS Physics\nMS Physics"));
        v.findViewById(R.id.btnMath).setOnClickListener(x -> act.openDepartment("Mathematics", "Dr. Usman Raza", "Room 301, Math Block", "0511234569", "BS Math\nMS Math"));
        v.findViewById(R.id.btnIslamic).setOnClickListener(x -> act.openDepartment("Islamic Studies", "Dr. Fatima Noor", "Room 401, Arts Block", "0511234570", "BS Islamic Studies\nMA Islamic Studies"));
        v.findViewById(R.id.btnEnglish).setOnClickListener(x -> act.openDepartment("English", "Dr. John Smith", "Room 501, Arts Block", "0511234571", "BS English\nMA English"));
        v.findViewById(R.id.btnEco).setOnClickListener(x -> act.openDepartment("Economics", "Dr. Ayesha Malik", "Room 601, Admin Block", "0511234572", "BS Economics\nMS Economics"));
        return v;
    }
}