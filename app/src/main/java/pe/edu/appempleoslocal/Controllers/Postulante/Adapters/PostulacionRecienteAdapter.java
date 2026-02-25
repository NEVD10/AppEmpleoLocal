package pe.edu.appempleoslocal.Controllers.Postulante.Adapters;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

import pe.edu.appempleoslocal.Models.Repositories.PostulacionRepositorio.PostulacionResumen;
import pe.edu.appempleoslocal.R;

public class PostulacionRecienteAdapter extends RecyclerView.Adapter<PostulacionRecienteAdapter.ViewHolder> {

    private List<PostulacionResumen> postulaciones;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(PostulacionResumen postulacion);
    }

    public PostulacionRecienteAdapter(List<PostulacionResumen> postulaciones, OnItemClickListener listener) {
        this.postulaciones = postulaciones;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_postulacion_reciente, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        PostulacionResumen postulacion = postulaciones.get(position);
        holder.bind(postulacion, listener);
    }

    @Override
    public int getItemCount() {
        return postulaciones.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo, tvEmpresa, tvEstado;
        MaterialCardView cardEstado;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTituloPuesto);
            tvEmpresa = itemView.findViewById(R.id.tvNombreEmpresa);
            tvEstado = itemView.findViewById(R.id.tvEstado);
            cardEstado = itemView.findViewById(R.id.cardEstado);
        }

        public void bind(PostulacionResumen postulacion, OnItemClickListener listener) {
            tvTitulo.setText(postulacion.tituloOferta);
            tvEmpresa.setText(postulacion.nombreEmpresa);
            tvEstado.setText(postulacion.estado);

            Context context = itemView.getContext();
            int colorFondo, colorTexto;

            switch (postulacion.estado) {
                case "ENVIADA":
                    colorFondo = R.color.estado_enviada;
                    colorTexto = R.color.estado_enviada_texto;
                    break;
                case "VISTO":
                    colorFondo = R.color.estado_visto;
                    colorTexto = R.color.estado_visto_texto;
                    break;
                case "ENTREVISTA":
                    colorFondo = R.color.estado_entrevista;
                    colorTexto = R.color.estado_entrevista_texto;
                    break;
                case "FINALIZADA":
                default:
                    colorFondo = R.color.estado_finalizada;
                    colorTexto = R.color.estado_finalizada_texto;
                    break;
            }

            cardEstado.setCardBackgroundColor(ContextCompat.getColor(context, colorFondo));
            tvEstado.setTextColor(ContextCompat.getColor(context, colorTexto));

            itemView.setOnClickListener(v -> listener.onItemClick(postulacion));
        }
    }
}
