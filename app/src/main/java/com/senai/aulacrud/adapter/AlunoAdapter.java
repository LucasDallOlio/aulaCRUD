package com.senai.aulacrud.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.senai.aulacrud.R;
import com.senai.aulacrud.model.Aluno;

import java.util.List;

public class AlunoAdapter extends RecyclerView.Adapter<AlunoAdapter.AlunoViewHolder> {

    public interface OnAlunoActionListener {

        void onEditar(Aluno aluno);
        void onExcluir(Aluno aluno);
    }

    public List<Aluno> listaAlunos;
    private OnAlunoActionListener listener;

    public AlunoAdapter(List<Aluno> listaAlunos, OnAlunoActionListener listener) {
        this.listaAlunos = listaAlunos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public AlunoAdapter.AlunoViewHolder onCreateViewHolder(@NonNull ViewGroup parent,
                                                           int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout
                .item_aluno, parent, false);
        return new AlunoViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AlunoAdapter.AlunoViewHolder holder, int position) {
        Aluno aluno = listaAlunos.get(position);

        holder.txtNome.setText(aluno.getNome());
        holder.txtCurso.setText("Curso: " + aluno.getCurso());
        holder.txtIdade.setText("Idade: " + aluno.getIdade());

        holder.btnEditar.setOnClickListener(view -> listener.onEditar(aluno));

        holder.btnExcluir.setOnClickListener(view -> listener.onExcluir(aluno));

    }

    @Override
    public int getItemCount() {
        return listaAlunos.size();
    }

    public static class AlunoViewHolder extends RecyclerView.ViewHolder {

        TextView txtNome, txtCurso, txtIdade;
        Button btnEditar, btnExcluir;
        public AlunoViewHolder(@NonNull View itemView) {
            super(itemView);

            txtNome = itemView.findViewById(R.id.txtNome);
            txtCurso = itemView.findViewById(R.id.txtCurso);
            txtIdade = itemView.findViewById(R.id.txtIdade);

        }
    }
}
