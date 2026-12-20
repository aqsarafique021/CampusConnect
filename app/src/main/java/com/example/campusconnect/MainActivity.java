package com.example.campusconnect;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class MainActivity extends AppCompatActivity {
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        loadFragment(new HomeFragment());
        BottomNavigationView nav = findViewById(R.id.bottom_nav);
        nav.setOnItemSelectedListener(item -> {
            int id = item.getItemId();
            if (id == R.id.nav_home) loadFragment(new HomeFragment());
            else if (id == R.id.nav_departments) loadFragment(new DepartmentsFragment());
            else if (id == R.id.nav_contact) loadFragment(new ContactFragment());
            return true;
        });
    }
    void loadFragment(Fragment f) { getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, f).commit(); }
    public void openDepartment(String name, String hod, String room, String phone, String progs) {
        DepartmentDetailFragment f = new DepartmentDetailFragment();
        Bundle b = new Bundle(); b.putString("name", name); b.putString("hod", hod); b.putString("room", room); b.putString("phone", phone); b.putString("progs", progs);
        f.setArguments(b);
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, f).addToBackStack(null).commit();
    }
    @Override public boolean onCreateOptionsMenu(Menu menu) { getMenuInflater().inflate(R.menu.main_menu, menu); return true; }
    @Override public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menu_about) { Toast.makeText(this, "CampusConnect - NUP Islamabad\nVersion 1.0", Toast.LENGTH_LONG).show(); return true; }
        if (id == R.id.menu_share) { Intent i = new Intent(Intent.ACTION_SEND); i.setType("text/plain"); i.putExtra(Intent.EXTRA_TEXT, "Download CampusConnect - National University of Pakistan Islamabad App!"); startActivity(Intent.createChooser(i, "Share App")); return true; }
        if (id == R.id.menu_exit) { finish(); return true; }
        return super.onOptionsItemSelected(item);
    }
}