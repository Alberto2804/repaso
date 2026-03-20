package data;

import com.google.gson.annotations.SerializedName;
import java.util.List;

public class CombinedCreditsResponse {
    @SerializedName("cast")
    private List<MediaCredit> cast;

    public List<MediaCredit> getCast() { return cast; }
}