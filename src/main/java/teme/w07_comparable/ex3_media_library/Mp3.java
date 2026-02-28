package teme.w07_comparable.ex3_media_library;

import java.util.Objects;

class Mp3 extends MediaEntity {
    private final MediaType type = MediaType.MP3;
    private String title;
    private String singer;
    private String album;
    private int noOfDownloads;

    Mp3(String title, String singer, String album, int noOfDownloads) {
        super(MediaType.MP3, title, noOfDownloads);
        this.singer = singer;
        this.album = album;
        this.title = title;
        this.noOfDownloads = noOfDownloads;
    }

    public String getSinger() {
        return singer;
    }

    public String getAlbum() {
        return album;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Mp3 mp3 = (Mp3) o;
        return Objects.equals(singer, mp3.singer) &&
                Objects.equals(album, mp3.album);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), singer, album);
    }

    @Override
    public String toString() {
        return "Mp3{" +
                "type=" + type +
                ", title='" + title + '\'' +
                ", singer='" + singer + '\'' +
                ", album='" + album + '\'' +
                ", noOfDownloads=" + noOfDownloads +
                '}';
    }
}
