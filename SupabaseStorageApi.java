package FireStore;


public class ActorFavorito {
    private String documentId;
    private String userId;
    private int actorId;
    private String nombre;
    private String profilePath;

    public ActorFavorito() {}

    public ActorFavorito(String userId, int actorId, String nombre, String profilePath) {
        this.userId = userId;
        this.actorId = actorId;
        this.nombre = nombre;
        this.profilePath = profilePath;
    }

    public String getDocumentId() { return documentId; }
    public void setDocumentId(String documentId) { this.documentId = documentId; }
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    public int getActorId() { return actorId; }
    public void setActorId(int actorId) { this.actorId = actorId; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getProfilePath() { return profilePath; }
    public void setProfilePath(String profilePath) { this.profilePath = profilePath; }
}
