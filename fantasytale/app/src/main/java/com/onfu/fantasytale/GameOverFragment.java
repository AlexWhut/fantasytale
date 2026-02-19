package com.onfu.fantasytale;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

/**
 * Pantalla de Game Over.
 */
public class GameOverFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_game_over, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvCausa = view.findViewById(R.id.tv_causa_muerte);
        TextView tvRecursos = view.findViewById(R.id.tv_recursos_finales);
        Button btnReintentar = view.findViewById(R.id.btn_reintentar);
        Button btnMenu = view.findViewById(R.id.btn_volver_menu);

        tvCausa.setText(GameState.getCausaMuerte());
        tvRecursos.setText("Vida: " + GameState.vida + "  Oro: " + GameState.oro + "  Honor: " + GameState.honor);

        btnReintentar.setOnClickListener(v -> {
            MainActivity activity = (MainActivity) requireActivity();
            activity.restartGame();
        });

        btnMenu.setOnClickListener(v -> requireActivity().finish());
    }
}
