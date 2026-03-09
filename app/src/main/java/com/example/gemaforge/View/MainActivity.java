package com.example.gemaforge.View;

import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import androidx.appcompat.widget.Toolbar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;

import com.example.gemaforge.Adapter.ProjectAdapter;
import com.example.gemaforge.Model.Project;
import com.example.gemaforge.R;
import com.example.gemaforge.ViewModel.ProjectViewModel;
import com.google.android.material.navigation.NavigationView;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        DrawerLayout drawerLayout = findViewById(R.id.drawer_layout);
        Toolbar toolbar = findViewById(R.id.topAppBar);
        toolbar.setNavigationOnClickListener(v -> {
            drawerLayout.openDrawer(GravityCompat.START);
        });
        RecyclerView recyclerView = findViewById(R.id.projectsRecyclerView);
        ProjectAdapter adapter = new ProjectAdapter(new ArrayList<>());
        recyclerView.setLayoutManager(new androidx.recyclerview.widget.LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Подключаем ViewModel
        ProjectViewModel viewModel;
        viewModel = new ViewModelProvider(this).get(ProjectViewModel.class);
        viewModel.getProjects().observe(this, projects -> {
            if (projects.isEmpty()) {
                // Если в базе пусто, добавляем пару проектов для проверки
                DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
                viewModel.insert(new Project(1, "Стать бизнесс меном", LocalDate.parse("12-05-2026", formatter)));
                viewModel.insert(new Project(2, "Сделать дизайн проекта ?", LocalDate.parse("01-01-2026", formatter)));
            }
            adapter.setProjects(projects);
        });


        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(item ->{
            int id =item.getItemId();
            if (id == R.id.nav_profile)
            {

            }
            if (id == R.id.nav_settings)
            {

            }
            drawerLayout.closeDrawers();
            return true;
        });

    }
}