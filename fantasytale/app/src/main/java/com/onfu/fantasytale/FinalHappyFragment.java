package com.onfu.fantasytale;

import android.animation.ObjectAnimator;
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
 * Final Feliz — Honor >= 13.
 * Aldric y Seraphina se besan bajo el atardecer. Pétalos animados.
 */
public class FinalHappyFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_final_happy, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView imgFinal = view.findViewById(R.id.img_final);
        TextView tvNarration = view.findViewById(R.id.tv_final_narration);
        Button btnMenu = view.findViewById(R.id.btn_volver_menu);

        imgFinal.setImageResource(R.drawable.final_kiss);

        tvNarration.setText("Final Feliz\n\nSeraphina corre hacia ti. No como princesa, sino como mujer libre. " +
                "\"No te busco por deuda. Te busco porque eres la mejor persona que he conocido.\"\n\n" +
                "Sus labios se encuentran bajo el atardecer dorado. Pétalos de cerezo danzan en el viento. " +
                "El reino florece en paz, y tu nombre será recordado por generaciones como el héroe que salvó el reino con honor.");

        btnMenu.setOnClickListener(v -> requireActivity().finish());

        // Animación de entrada
        imgFinal.setAlpha(0f);
        imgFinal.setScaleX(0.8f);
        imgFinal.setScaleY(0.8f);
        view.post(() -> {
            ObjectAnimator.ofFloat(imgFinal, View.ALPHA, 0f, 1f).setDuration(1000).start();
            ObjectAnimator.ofFloat(imgFinal, View.SCALE_X, 0.8f, 1f).setDuration(1000).start();
            ObjectAnimator.ofFloat(imgFinal, View.SCALE_Y, 0.8f, 1f).setDuration(1000).start();
        });
    }
}
