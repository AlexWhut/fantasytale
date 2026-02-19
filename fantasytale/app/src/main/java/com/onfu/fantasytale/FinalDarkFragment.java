package com.onfu.fantasytale;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Final Oscuro — Honor 0–3.
 * Estatua rota. Nadie recuerda a Aldric.
 */
public class FinalDarkFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_final_dark, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView imgFinal = view.findViewById(R.id.img_final);
        TextView tvNarration = view.findViewById(R.id.tv_final_narration);
        Button btnMenu = view.findViewById(R.id.btn_volver_menu);

        imgFinal.setImageResource(R.drawable.broken_statue);

        tvNarration.setText("Final Oscuro\n\nEl reino recuerda a Aldric como el héroe que pudo ser. " +
                "Una estatua rota en la plaza lleva tu nombre... pero nadie recuerda por qué se rompió.\n\n" +
                "Solo quedan susurros de lo que sacrificaste y lo que perdiste. " +
                "La oscuridad consume el recuerdo de tus acciones.");

        btnMenu.setOnClickListener(v -> requireActivity().finish());
    }
}
