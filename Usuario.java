package data;

import com.google.gson.annotations.SerializedName;

public class MediaCredit {
    @SerializedName("id")
    private int id;
    @SerializedName("title")
    private String title;
    @SerializedName("name")
    private String name;
    @SerializedName("poster_path")
    private String posterPath;
    @SerializedName("media_type")
    private String mediaType;

    public int getId() { return id; }
    public String getTitle() { return title != null ? title : name; }
    public String getPosterPath() { return posterPath; }
    public String getMediaType() { return mediaType; }
}