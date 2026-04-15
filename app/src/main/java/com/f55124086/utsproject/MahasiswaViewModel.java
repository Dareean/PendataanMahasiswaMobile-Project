package com.f55124086.utsproject;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import java.util.List;
import java.util.concurrent.Executors;

public class MahasiswaViewModel extends AndroidViewModel {
    private DatabaseHelper databaseHelper;
    private MutableLiveData<List<Mahasiswa>> listMahasiswa = new MutableLiveData<>();
    private MutableLiveData<Boolean> insertStatus = new MutableLiveData<>();

    public MahasiswaViewModel(@NonNull Application application) {
        super(application);
        databaseHelper = new DatabaseHelper(application);
        loadSemuaMahasiswa();
    }

    public LiveData<List<Mahasiswa>> getListMahasiswa() { return listMahasiswa; }
    public LiveData<Boolean> getInsertStatus() { return insertStatus; }

    public void loadSemuaMahasiswa() {
        Executors.newSingleThreadExecutor().execute(() -> {
            List<Mahasiswa> data = databaseHelper.getAllMahasiswa();
            listMahasiswa.postValue(data);
        });
    }

    public void tambahMahasiswa(String nim, String nama, String jurusan) {
        Executors.newSingleThreadExecutor().execute(() -> {
            boolean success = databaseHelper.addMahasiswa(nim, nama, jurusan);
            insertStatus.postValue(success);
            if(success) loadSemuaMahasiswa(); // Refresh data otomatis
        });
    }
}
