package data;


import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CreditsResponse {
    @SerializedName("cast")
    private List<Actor> cast;

    public List<Actor> getCast() { return cast; }
}
