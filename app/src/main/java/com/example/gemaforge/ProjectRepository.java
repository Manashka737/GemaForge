package com.example.gemaforge;

import android.app.Application;

import androidx.lifecycle.LiveData;

import com.example.gemaforge.Model.AppDataBase;
import com.example.gemaforge.Model.Project;
import com.example.gemaforge.Model.ProjectDao;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProjectRepository {
    private ProjectDao projectDao;
    private LiveData<List<Project>> allProjects;

    private final ExecutorService executorService = Executors.newFixedThreadPool(4);

    public ProjectRepository (Application application)
    {
        AppDataBase db =AppDataBase.getDataBase(application);
        projectDao = db.projectDao();
        allProjects = projectDao.getProjects();
    }
    public  LiveData<List<Project>> getProjects ()
    {
        return allProjects;
    }

    public void insert (Project project)
    {
        executorService.execute(()->{
            projectDao.insert(project);
        });
    }


}
