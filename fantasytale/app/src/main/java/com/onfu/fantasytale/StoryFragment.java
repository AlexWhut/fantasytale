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
 * Fragment genérico para mostrar cualquiera de las 20 escenas.
 * Muestra costos de cada decisión en los botones.
 */
public class StoryFragment extends Fragment {

    private static final String ARG_SCENE_ID = "scene_id";
    private int sceneId;

    public static StoryFragment newInstance(int sceneId) {
        StoryFragment fragment = new StoryFragment();
        Bundle args = new Bundle();
        args.putInt(ARG_SCENE_ID, sceneId);
        fragment.setArguments(args);
        return fragment;
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (getArguments() != null) {
            sceneId = getArguments().getInt(ARG_SCENE_ID, 1);
        }
    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_story, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        ImageView background = view.findViewById(R.id.story_background);
        ImageView character = view.findViewById(R.id.story_character);
        TextView narration = view.findViewById(R.id.story_narration);
        Button optionA = view.findViewById(R.id.story_option_a);
        Button optionB = view.findViewById(R.id.story_option_b);
        ParticleView particleView = view.findViewById(R.id.particle_view);

        StoryScene scene = StoryRepository.getScene(sceneId);
        if (scene == null) return;

        // Cargar fondo
        int bgResId = getResources().getIdentifier(
                scene.getBackgroundAsset(), "drawable", requireContext().getPackageName());
        if (bgResId != 0) background.setImageResource(bgResId);

        // Cargar personaje
        int charResId = getResources().getIdentifier(
                scene.getCharacterAsset(), "drawable", requireContext().getPackageName());
        if (charResId != 0) character.setImageResource(charResId);

        // Narración
        narration.setText(scene.getNarration());

        // Partículas mágicas — color según el fondo de la escena
        particleView.setParticleColor(ParticleView.colorForBackground(scene.getBackgroundAsset()));
        particleView.startParticles();

        // Botones con costos visibles
        optionA.setText(scene.getOptionAWithCosts());
        optionB.setText(scene.getOptionBWithCosts());

        optionA.setOnClickListener(v -> {
            MainActivity activity = (MainActivity) requireActivity();
            activity.onChoiceSelected(true);
        });

        optionB.setOnClickListener(v -> {
            MainActivity activity = (MainActivity) requireActivity();
            activity.onChoiceSelected(false);
        });

        // Animación de entrada del personaje
        character.setAlpha(0f);
        character.setTranslationX(-200f);
        view.post(() -> {
            ObjectAnimator fadeIn = ObjectAnimator.ofFloat(character, View.ALPHA, 0f, 1f);
            ObjectAnimator slideIn = ObjectAnimator.ofFloat(character, View.TRANSLATION_X, -200f, 0f);
            fadeIn.setDuration(500);
            slideIn.setDuration(500);
            fadeIn.start();
            slideIn.start();
        });
    }
}
