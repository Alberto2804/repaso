package com.example.proyectoenero;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.proyectoenero.R;
import com.example.proyectoenero.databinding.FragmentActoresFavoritosBinding;
import com.google.firebase.auth.FirebaseAuth;

import FireStore.ActorFavorito;
import FireStore.ActoresFavoritosViewModel;
import ui.ActorFavoritoAdapter;

public class ActoresFavoritosFragment extends Fragment {

    private FragmentActoresFavoritosBinding binding;
    private ActoresFavoritosViewModel viewModel;
    private ActorFavoritoAdapter adapter;

    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        binding = FragmentActoresFavoritosBinding.inflate(inflater, container, false);
        return binding.getRoot();
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(this).get(ActoresFavoritosViewModel.class);

        binding.rvFavoritos.setLayoutManager(new LinearLayoutManager(getContext()));

        adapter = new ActorFavoritoAdapter(new ActorFavoritoAdapter.OnActorFavClickListener() {
            @Override
            public void onEliminarClick(ActorFavorito actor) {
                viewModel.eliminarActor(actor.getDocumentId());
                mostrarDialogo("Eliminado", "El actor ha sido eliminado de tu lista de favoritos.");
            }

            @Override
            public void onItemClick(ActorFavorito actor) {
                Bundle bundle = new Bundle();
                bundle.putInt("actor_id", actor.getActorId());
                bundle.putString("actor_nombre", actor.getNombre());
                bundle.putString("actor_profile", actor.getProfilePath());
                Navigation.findNavController(view).navigate(R.id.action_actoresFavoritosFragment_to_actorDetalleFragment, bundle);
            }
        });

        binding.rvFavoritos.setAdapter(adapter);

        if (FirebaseAuth.getInstance().getCurrentUser() != null) {
            String userId = FirebaseAuth.getInstance().getCurrentUser().getUid();
            viewModel.getActoresFavoritos(userId).observe(getViewLifecycleOwner(), lista -> {
                adapter.setLista(lista);
            });
        } else {
            mostrarDialogo("Aviso", "Debes iniciar sesión para ver tus actores favoritos.");
        }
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