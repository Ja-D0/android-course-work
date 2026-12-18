package ru.coursework.personal;

import android.app.Application;

import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.MutableLiveData;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import ru.coursework.personal.data.Catalog;
import ru.coursework.personal.data.Library;

public class CatalogViewModel extends AndroidViewModel {
    private final ExecutorService worker = Executors.newSingleThreadExecutor();
    final MutableLiveData<Catalog> catalog = new MutableLiveData<>();
    final Library library;
    boolean showingFavorites;

    public CatalogViewModel(Application application) {
        super(application);
        library = new Library(application);
        reload();
    }

    void reload() {
        catalog.setValue(null);
        worker.execute(() -> catalog.postValue(library.loadCatalog()));
    }

    @Override
    protected void onCleared() {
        worker.shutdownNow();
    }
}
