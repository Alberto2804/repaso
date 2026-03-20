package FireStore;


import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import java.util.List;

public class ActoresFavoritosViewModel extends ViewModel {
    private ActoresFavoritosRepository repository = new ActoresFavoritosRepository();

    public void guardarActor(ActorFavorito actor) { repository.guardarActor(actor); }
    public void eliminarActor(String documentId) { repository.eliminarActor(documentId); }
    public LiveData<List<ActorFavorito>> getActoresFavoritos(String userId) {
        return repository.getActoresFavoritos(userId);
    }
}
