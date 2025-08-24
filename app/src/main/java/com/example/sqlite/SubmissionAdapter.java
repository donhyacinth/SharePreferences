package com.example.sqlite;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SubmissionAdapter extends RecyclerView.Adapter<SubmissionAdapter.ViewHolder> {

    private Context context;
    private List<Submission> submissions;
    private DatabaseHelper db;

    public SubmissionAdapter(Context context, List<Submission> submissions, DatabaseHelper db) {
        this.context = context;
        this.submissions = submissions;
        this.db = db;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_submission, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Submission sub = submissions.get(position);

        holder.tvName.setText(sub.getName());
        holder.tvEmail.setText(sub.getEmail());
        holder.tvPhone.setText(sub.getPhone());
        holder.tvSubject.setText(sub.getSubject());
        holder.tvMessage.setText(sub.getMessage());

        holder.btnDelete.setOnClickListener(v -> {
            boolean deleted = db.deleteSubmission(sub.getId());
            if (deleted) {
                submissions.remove(position);
                notifyItemRemoved(position);
                notifyItemRangeChanged(position, submissions.size());
                Toast.makeText(context, "Submission deleted", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return submissions.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvEmail, tvPhone, tvSubject, tvMessage;
        ImageButton btnDelete;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.tvName);
            tvEmail = itemView.findViewById(R.id.tvEmail);
            tvPhone = itemView.findViewById(R.id.tvPhone);
            tvSubject = itemView.findViewById(R.id.tvSubject);
            tvMessage = itemView.findViewById(R.id.tvMessage);
            btnDelete = itemView.findViewById(R.id.btnDelete);
        }
    }
}
