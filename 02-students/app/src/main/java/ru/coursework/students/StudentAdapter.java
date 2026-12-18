package ru.coursework.students;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

final class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.Holder> {
    interface OnStudentClick {
        void open(Student student);
    }

    private final List<Student> students;
    private final OnStudentClick onClick;

    StudentAdapter(List<Student> students, OnStudentClick onClick) {
        this.students = students;
        this.onClick = onClick;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new Holder((TextView) inflater.inflate(R.layout.item_student, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Student student = students.get(position);
        holder.row.setText(holder.row.getContext().getString(R.string.row, student.name, student.group));
        holder.row.setOnClickListener(view -> onClick.open(student));
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final TextView row;

        Holder(TextView row) {
            super(row);
            this.row = row;
        }
    }
}
