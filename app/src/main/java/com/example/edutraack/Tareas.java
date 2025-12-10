package com.example.edutraack;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class TaskAdapter extends RecyclerView.Adapter<TaskAdapter.ViewHolder> {

    ArrayList<String> tasks;
    ArrayList<Boolean> completed;
    Context context;

    public TaskAdapter(Context context, ArrayList<String> tasks, ArrayList<Boolean> completed) {
        this.context = context;
        this.tasks = tasks;
        this.completed = completed;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_tarea, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvTask.setText(tasks.get(position));
        holder.checkDone.setChecked(completed.get(position));

        holder.checkDone.setOnClickListener(v -> {
            completed.set(position, holder.checkDone.isChecked());
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return tasks.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTask;
        CheckBox checkDone;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTask = itemView.findViewById(R.id.tvTask);
            checkDone = itemView.findViewById(R.id.checkDone);
        }
    }
}
