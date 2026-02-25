package pe.edu.appempleoslocal.Controllers.Postulante.Adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

import pe.edu.appempleoslocal.Models.Entities.Habilidad;

public class HabilidadBusquedaAdapter extends RecyclerView.Adapter<HabilidadBusquedaAdapter.ViewHolder> {

    private List<Habilidad> habilidades;
    private OnHabilidadClickListener listener;

    public interface OnHabilidadClickListener {
        void onHabilidadClick(Habilidad habilidad);
    }

    public HabilidadBusquedaAdapter(List<Habilidad> habilidades, OnHabilidadClickListener listener) {
        this.habilidades = habilidades;
        this.listener = listener;
    }

    public void setHabilidades(List<Habilidad> habilidades) {
        this.habilidades = habilidades;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(android.R.layout.simple_list_item_1, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Habilidad habilidad = habilidades.get(position);
        holder.textView.setText(habilidad.getNombre());
        holder.itemView.setOnClickListener(v -> listener.onHabilidadClick(habilidad));
    }

    @Override
    public int getItemCount() {
        return habilidades.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textView;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textView = itemView.findViewById(android.R.id.text1);
        }
    }
}
