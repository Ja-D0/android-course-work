package ru.coursework.notes;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;

public class EditorState extends ViewModel {
    LiveData<Boolean> pendingWrite;
}
