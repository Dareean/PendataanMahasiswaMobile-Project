package com.f55124086.utsproject;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class MahasiswaAdapter extends RecyclerView.Adapter<MahasiswaAdapter.ViewHolder> {

    private ArrayList<Mahasiswa> listMahasiswa;

    public MahasiswaAdapter(ArrayList<Mahasiswa> listMahasiswa) {
        this.listMahasiswa = listMahasiswa;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_row_mahasiswa, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Mahasiswa mahasiswa = listMahasiswa.get(position);
        holder.tvNim.setText("NIM: " + mahasiswa.getNim());
        holder.tvNama.setText("Nama: " + mahasiswa.getNama());
        holder.tvJurusan.setText("Jurusan: " + mahasiswa.getJurusan());
    }

    @Override
    public int getItemCount() {
        return listMahasiswa.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNim, tvNama, tvJurusan;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNim = itemView.findViewById(R.id.tvNim);
            tvNama = itemView.findViewById(R.id.tvNama);
            tvJurusan = itemView.findViewById(R.id.tvJurusan);
        }
    }
}
