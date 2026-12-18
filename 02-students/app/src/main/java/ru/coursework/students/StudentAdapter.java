package ru.coursework.students;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

final class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.Holder> {
    interface OnStudentClick {
        void open(Student student);
    }

    private static final int[] BACKGROUNDS = {R.color.sky, R.color.peach, R.color.lilac, R.color.mint};
    private static final int[] FOREGROUNDS = {R.color.blue, R.color.orange, R.color.purple, R.color.green};

    private String selectedName;
    private final List<Student> students;
    private final OnStudentClick onClick;

    StudentAdapter(List<Student> students, OnStudentClick onClick) {
        this.students = students;
        this.onClick = onClick;
    }

    static String initials(String name) {
        return name.substring(0, 1) + name.charAt(name.lastIndexOf(' ') + 1);
    }

    void highlightSelection(String name) {
        String previous = selectedName;
        selectedName = name;
        for (int i = 0; i < students.size(); i++) {
            String rowName = students.get(i).name;
            if (rowName.equals(previous) || rowName.equals(name)) {
                notifyItemChanged(i);
            }
        }
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        LayoutInflater inflater = LayoutInflater.from(parent.getContext());
        return new Holder(inflater.inflate(R.layout.item_student, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Student student = students.get(position);
        int colorIndex = position % BACKGROUNDS.length;
        boolean selected = student.name.equals(selectedName);
        var context = holder.itemView.getContext();
        holder.avatar.setText(initials(student.name));
        holder.avatar.setBackgroundTintList(context.getColorStateList(BACKGROUNDS[colorIndex]));
        holder.avatar.setTextColor(context.getColor(FOREGROUNDS[colorIndex]));
        holder.name.setText(student.name);
        holder.name.setTextColor(context.getColor(selected ? R.color.blue : R.color.ink));
        holder.group.setText(student.group);
        holder.arrow.setImageTintList(selected ? context.getColorStateList(R.color.blue) : null);
        holder.itemView.setOnClickListener(view -> onClick.open(student));
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final TextView avatar;
        final TextView name;
        final TextView group;
        final ImageView arrow;

        Holder(View row) {
            super(row);
            avatar = row.findViewById(R.id.initials);
            name = row.findViewById(R.id.name);
            group = row.findViewById(R.id.group);
            arrow = row.findViewById(R.id.arrow);
        }
    }
}
