package FireStore; // ¡Comprueba que sea tu paquete correcto!

import android.util.Log;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;

import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.List;

public class ActoresFavoritosRepository {
    private FirebaseFirestore db = FirebaseFirestore.getInstance();
    private final String COLLECTION = "actores_favoritos";

    public void guardarActor(ActorFavorito actor) {
        String idUnico = actor.getUserId() + "_" + actor.getActorId();

        DocumentReference docRef = db.collection(COLLECTION).document(idUnico);
        actor.setDocumentId(idUnico);

        docRef.set(actor)
                .addOnSuccessListener(aVoid -> Log.d("FAVORITOS_DEBUG", "¡Actor guardado/actualizado sin duplicar!"))
                .addOnFailureListener(e -> Log.e("FAVORITOS_DEBUG", "ERROR al guardar el actor: ", e));
    }

    public void eliminarActor(String documentId) {
        db.collection(COLLECTION).document(documentId).delete()
                .addOnSuccessListener(aVoid -> Log.d("FAVORITOS_DEBUG", "¡Actor eliminado de Firebase!"))
                .addOnFailureListener(e -> Log.e("FAVORITOS_DEBUG", "ERROR al eliminar el actor: ", e));
    }

    public LiveData<List<ActorFavorito>> getActoresFavoritos(String userId) {
        MutableLiveData<List<ActorFavorito>> liveData = new MutableLiveData<>();

        db.collection(COLLECTION).whereEqualTo("userId", userId)
                .addSnapshotListener((value, error) -> {
                    if (error != null) {
                        Log.e("FAVORITOS_DEBUG", "ERROR al leer los actores: ", error);
                        return;
                    }
                    if (value != null) {
                        List<ActorFavorito> lista = new ArrayList<>();
                        for (DocumentSnapshot doc : value.getDocuments()) {
                            ActorFavorito actor = doc.toObject(ActorFavorito.class);
                            if (actor != null) {
                                actor.setDocumentId(doc.getId());
                                lista.add(actor);
                            }
                        }
                        liveData.setValue(lista);
                        Log.d("FAVORITOS_DEBUG", "Actores cargados desde Firebase: " + lista.size());
                    }
                });
        return liveData;
    }
}