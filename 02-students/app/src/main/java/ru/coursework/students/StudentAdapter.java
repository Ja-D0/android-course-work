package ru.coursework.students;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import ru.coursework.students.databinding.ItemStudentBinding;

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
        return new Holder(ItemStudentBinding.inflate(inflater, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Student student = students.get(position);
        int colorIndex = position % BACKGROUNDS.length;
        boolean selected = student.name.equals(selectedName);
        var context = holder.itemView.getContext();
        ItemStudentBinding binding = holder.binding;
        binding.initials.setText(initials(student.name));
        binding.initials.setBackgroundTintList(context.getColorStateList(BACKGROUNDS[colorIndex]));
        binding.initials.setTextColor(context.getColor(FOREGROUNDS[colorIndex]));
        binding.name.setText(student.name);
        binding.name.setTextColor(context.getColor(selected ? R.color.blue : R.color.ink));
        binding.group.setText(student.group);
        binding.arrow.setImageTintList(selected ? context.getColorStateList(R.color.blue) : null);
        holder.itemView.setOnClickListener(view -> onClick.open(student));
    }

    @Override
    public int getItemCount() {
        return students.size();
    }

    static final class Holder extends RecyclerView.ViewHolder {
        final ItemStudentBinding binding;

        Holder(ItemStudentBinding binding) {
            super(binding.getRoot());
            this.binding = binding;
        }
    }
}
