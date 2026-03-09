package com.example.gemaforge.Adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.gemaforge.Model.Project;
import com.example.gemaforge.R;
import com.example.gemaforge.ViewModel.ProjectViewModel;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class ProjectAdapter extends RecyclerView.Adapter<ProjectAdapter.ProjectViewHolder> {
    private List<Project> projectList = new ArrayList<>();

    public ProjectAdapter(List<Project> projects)
    {
        this.projectList = (projects != null) ? projects : new ArrayList<>();
    }
    public void setProjects (List<Project> projects)
    {
    this.projectList = projects;
    notifyDataSetChanged();
    }


    @Override
    public ProjectViewHolder onCreateViewHolder (@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_project,parent,false);
        return new ProjectViewHolder(view);
    }
    @Override
    public  void onBindViewHolder(ProjectViewHolder pro,int position)
    {
        Project currentProject = projectList.get(position);
        pro.projectName.setText(currentProject.getName());
        pro.projectDedLine.setText(currentProject.getFormattedDeadline());

        pro.openProjectBt.setOnClickListener(v->
        {


        });

    }

    @Override
    public  int getItemCount()
    {
        return projectList.size();
    }


    public class ProjectViewHolder extends RecyclerView.ViewHolder {
        TextView projectName;
        TextView projectDedLine;
        MaterialButton openProjectBt;
        public ProjectViewHolder (View viewItem)
        {
            super(viewItem);
            projectName = viewItem.findViewById(R.id.projectName);
            projectDedLine = viewItem.findViewById(R.id.dedline);
            openProjectBt = viewItem.findViewById(R.id.openProjectBt);
        }

    }

}
