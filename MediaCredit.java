package com.example.proyectoenero;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.bumptech.glide.Glide;
import com.example.proyectoenero.databinding.FragmentActorDetalleBinding;
import com.google.firebase.auth.FirebaseAuth;

import FireStore.ActorFavorito;
import FireStore.ActoresFavoritosViewModel;
import ui.ActorCreditsAdapter;
import viewmodel.TmdbViewModel;

public class ActorDetalleFragment extends Fragment {

    private FragmentActorDetalleBinding binding;
    private TmdbViewModel tmdbViewModel;
    private ActoresFavoritosViewModel favoritosViewModel;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentActorDetalleBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        tmdbViewModel = new ViewModelProvider(this).get(TmdbViewModel.class);
        favoritosViewModel = new ViewModelProvider(this).get(ActoresFavoritosViewModel.class);

        int actorId = 0;
        String actorNombre = "";
        String actorProfile = null;

        if (getArguments() != null) {
            actorId = getArguments().getInt("actor_id");
            actorNombre = getArguments().getString("actor_nombre");
            actorProfile = getArguments().getString("actor_profile");
        }

        binding.txtActorNameTitle.setText(actorNombre);
        if (actorProfile != null) {
            Glide.with(this).load("https://image.tmdb.org/t/p/w500" + actorProfile).into(binding.imgActorPerfil);
        }

        binding.rvActorCredits.setLayoutManager(new LinearLayoutManager(getContext(), LinearLayoutManager.HORIZONTAL, false));
        ActorCreditsAdapter creditsAdapter = new ActorCreditsAdapter();
        binding.rvActorCredits.setAdapter(creditsAdapter);

        tmdbViewModel.getPersonCredits(actorId).observe(getViewLifecycleOwner(), response -> {
            if (response != null && response.getCast() != null) {
                creditsAdapter.setLista(response.getCast());
            }
        });

        int finalActorId = actorId;
        String finalActorNombre = actorNombre;
        String finalActorProfile = actorProfile;

        binding.btnFavorito.setOnClickListener(v -> {
            if (FirebaseAuth.getInstance().getCurrentUser() != null) {
                String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
                ActorFavorito fav = new ActorFavorito(userId, finalActorId, finalActorNombre, finalActorProfile);
                favoritosViewModel.guardarActor(fav);
                mostrarDialogo("Éxito", "El actor ha sido añadido a tu lista de favoritos.");
            } else {
                mostrarDialogo("Aviso", "Debes iniciar sesión para añadir actores a favoritos.");
            }
        });
    }

    private void mostrarDialogo(String titulo, String mensaje) {
        if (getContext() != null) {
            new androidx.appcompat.app.AlertDialog.Builder(requireContext())
                    .setTitle(titulo)
                    .setMessage(mensaje)
                    .setPositiveButton("Aceptar", null)
                    .show();
        }
    }

    @Override
    public void onDestroyView() {
        super.onDestroyView();
        binding = null;
    }
}