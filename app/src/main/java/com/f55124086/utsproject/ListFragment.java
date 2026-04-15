package com.f55124086.utsproject;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class ListFragment extends Fragment {

    private RecyclerView recyclerView;
    private MahasiswaAdapter adapter;
    private ArrayList<Mahasiswa> list;
    private MahasiswaViewModel mahasiswaViewModel;

    public ListFragment() {
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_list, container, false);

        recyclerView = view.findViewById(R.id.rvMahasiswa);
        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        list = new ArrayList<>();
        adapter = new MahasiswaAdapter(list);
        recyclerView.setAdapter(adapter);

        return view;
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        mahasiswaViewModel = new ViewModelProvider(requireActivity()).get(MahasiswaViewModel.class);
        mahasiswaViewModel.getListMahasiswa().observe(getViewLifecycleOwner(), this::updateData);
        mahasiswaViewModel.loadSemuaMahasiswa();
    }

    private void updateData(List<Mahasiswa> data) {
        list.clear();
        if (data != null) {
            list.addAll(data);
        }
        adapter.notifyDataSetChanged();
    }
}