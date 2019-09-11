package com.shirleypaden.android.handknitgarmentdesign.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.shirleypaden.android.handknitgarmentdesign.R;
import com.shirleypaden.android.handknitgarmentdesign.domains.Project;

import java.util.ArrayList;

/**
 * Created by johnkennedy on 2/23/17.
 */

public class MainProjectsAdapter extends RecyclerView.Adapter<MainProjectsAdapter.ViewHolder> {
    private ArrayList<Project> allProjects;

    // Provide a reference to the views for each data item
    // Complex data items may need more than one view per item, and
    // you provide access to all the views for a data item in a view holder
    public static class ViewHolder extends RecyclerView.ViewHolder {
        // each data item is just a string in this case
        View mView;
        CardView cv;
        TextView tv_title;
        TextView tv_description;
        TextView tv_proj_type;
        public ViewHolder(View v) {
            super(v);
            mView = v;
            cv = (CardView) mView.findViewById(R.id.rv_cardView);
            tv_title = (TextView) mView.findViewById(R.id.rv_prev_proj_title);
            tv_description = (TextView) mView.findViewById(R.id.rv_prev_proj_desc);
            tv_proj_type = (TextView) mView.findViewById(R.id.rv_prev_proj_type);
        }
    }

    // Provide a suitable constructor (depends on the kind of dataset)
    public MainProjectsAdapter(ArrayList<Project> allProjects) {
        this.allProjects = allProjects;
    }

    // Create new views (invoked by the layout manager)
    @Override
    public MainProjectsAdapter.ViewHolder onCreateViewHolder(ViewGroup parent,
                                                   int viewType) {
        // create a new view
        View v = (View) LayoutInflater.from(parent.getContext())
                .inflate(R.layout.list_item_main_project, parent, false);

        ViewHolder vh = new ViewHolder(v);
        return vh;
    }

    // Replace the contents of a view (invoked by the layout manager)
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        // Fill the textviews with the project information for this position
        holder.tv_title.setText(allProjects.get(position).getProjName());
        holder.tv_description.setText(allProjects.get(position).getProjDetail());
        holder.tv_proj_type.setText(allProjects.get(position).getProjType());
    }

    // Return the size of your dataset (invoked by the layout manager)
    @Override
    public int getItemCount() {
        return allProjects.size();
    }
}
