package teme.w07_comparable.ex3_media_library;

import java.util.Objects;

class Video extends MediaEntity {
    private final MediaType type = MediaType.VIDEO;
    private String title;
    private int duration;
    private boolean fullHD;
    private int noOfDownloads;

    Video(String title, int duration, boolean fullHD, int noOfDownloads) {
        super(MediaType.VIDEO, title, noOfDownloads);
        this.duration = duration;
        this.fullHD = fullHD;
        this.title = title;
        this.noOfDownloads = noOfDownloads;
    }

    public int getDuration() {
        return duration;
    }

    public boolean isFullHD() {
        return fullHD;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        if (!super.equals(o)) return false;
        Video video = (Video) o;
        return duration == video.duration &&
                fullHD == video.fullHD;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), duration, fullHD);
    }

    @Override
    public String toString() {
        return "Video{" +
                "type=" + type +
                ", title='" + title + '\'' +
                ", duration=" + duration +
                ", fullHD=" + fullHD +
                ", noOfDownloads=" + noOfDownloads +
                '}';
    }
}
