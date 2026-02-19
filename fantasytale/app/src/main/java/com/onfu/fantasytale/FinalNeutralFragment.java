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
 * Final Neutro — Honor 4–7.
 * Aldric vuelve a su herrería. Carta sin abrir.
 */
public class FinalNeutralFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_final_neutral, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView imgFinal = view.findViewById(R.id.img_final);
        TextView tvNarration = view.findViewById(R.id.tv_final_narration);
        Button btnMenu = view.findViewById(R.id.btn_volver_menu);

        imgFinal.setImageResource(R.drawable.hero_aldric);

        tvNarration.setText("Final Neutro\n\nAldric vuelve a su herrería en silencio. " +
                "La gente lo saluda con respeto, pero sin entusiasmo.\n\n" +
                "Años después, recibe una carta de Seraphina. La mira largo rato... " +
                "y decide no abrirla. Algunas historias es mejor dejarlas cerradas.");

        btnMenu.setOnClickListener(v -> requireActivity().finish());
    }
}
