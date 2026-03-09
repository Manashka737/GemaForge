package com.example.gemaforge.ViewModel;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.example.gemaforge.Model.Project;
import com.example.gemaforge.ProjectRepository;


import java.util.List;


//здесь будет логика загрузки данных (из БД или репозитория

public class ProjectViewModel extends AndroidViewModel {
    private ProjectRepository repository;
   private final LiveData<List<Project>> projects ;

    public ProjectViewModel(Application application) {
        super(application);
        repository = new ProjectRepository(application);
        projects = repository.getProjects();
    }
    public LiveData<List<Project>> getProjects () {
        return projects;
    }
    public void insert (Project project)
    {
        repository.insert(project);
    }

}
