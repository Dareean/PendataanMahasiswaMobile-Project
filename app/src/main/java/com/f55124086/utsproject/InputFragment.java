package com.f55124086.utsproject;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.f55124086.utsproject.databinding.FragmentInputBinding;

public class InputFragment extends Fragment {
    private FragmentInputBinding binding;
    private MahasiswaViewModel mahasiswaViewModel;
    private boolean submitRequested = false;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        binding = FragmentInputBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        // Inisialisasi ViewModel
        mahasiswaViewModel = new ViewModelProvider(requireActivity()).get(MahasiswaViewModel.class);

        mahasiswaViewModel.getInsertStatus().observe(getViewLifecycleOwner(), isSuccess -> {
            if (!submitRequested || isSuccess == null) {
                return;
            }

            submitRequested = false;
            if (Boolean.TRUE.equals(isSuccess)) {
                Toast.makeText(getContext(), "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                binding.etNim.setText("");
                binding.etNama.setText("");
                binding.etJurusan.setText("");
            } else {
                Toast.makeText(getContext(), "Data gagal disimpan", Toast.LENGTH_SHORT).show();
            }
        });

        binding.btnSimpan.setOnClickListener(v -> {
            String nim = binding.etNim.getText().toString().trim();
            String nama = binding.etNama.getText().toString().trim();
            String jurusan = binding.etJurusan.getText().toString().trim();

            if (!nim.isEmpty() && !nama.isEmpty() && !jurusan.isEmpty()) {
                submitRequested = true;
                mahasiswaViewModel.tambahMahasiswa(nim, nama, jurusan);
            } else {
                Toast.makeText(getContext(), "Mohon lengkapi semua data", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}
