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
 * Final Bueno — Honor 8–12.
 * Seraphina y Aldric se respetan profundamente.
 */
public class FinalGoodFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_final_good, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView imgFinal = view.findViewById(R.id.img_final);
        TextView tvNarration = view.findViewById(R.id.tv_final_narration);
        Button btnMenu = view.findViewById(R.id.btn_volver_menu);

        imgFinal.setImageResource(R.drawable.princess_seraphina);

        tvNarration.setText("🤝 Final Bueno\n\nSeraphina y Aldric se miran con respeto profundo. " +
                "Ella parte a gobernar sola, pero antes te abraza.\n\n" +
                "\"Gracias por recordarme que el honor existe.\"\n\n" +
                "Aldric sonríe. No consiguió el amor, pero ganó algo más valioso: la admiración sincera de un reino entero.");

        btnMenu.setOnClickListener(v -> requireActivity().finish());
    }
}
