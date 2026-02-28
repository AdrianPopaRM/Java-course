package teme.w07_comparable.ex3_media_library;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

class Library {
    private List<MediaEntity> listMedia = new ArrayList<>();

    public List<MediaEntity> getTop20() {
        List<MediaEntity> listTop20 = new ArrayList<>();
        Collections.sort(listMedia, new SortByNoOfDownloads());

        Iterator<MediaEntity> itMedia = listMedia.iterator();
        int counterTop20 = 0;
        while (itMedia.hasNext() && counterTop20 < 20) {
            listTop20.add(itMedia.next());
            counterTop20++;
        }

        return listTop20;
    }

    public List<MediaEntity> getArchive() {
        List<MediaEntity> archivedList = new ArrayList<>();
        List<MediaEntity> copyList = new ArrayList<>();

        if (listMedia.size() >= 21) {
            copyList.addAll(listMedia);
            Collections.sort(copyList, new SortByNoOfDownloads());
            for (int i = 20; i < copyList.size(); i++) {
                archivedList.add(copyList.get(i));
            }
        }
        return archivedList;
    }

    void addMedia(MediaEntity... medias) { //using varargs params, you can handle 'medias' as an array of MediaEntity objects inside the function
        for (int i = 0; i < medias.length; i++) {
            listMedia.add(medias[i]);
        }
    }

    List<MediaEntity> findByType(MediaType type) {
        List<MediaEntity> foundedTypeFromList = new ArrayList<>();
        if (listMedia.size() != 0) {
            for (int i = 0; i < listMedia.size(); i++) {
                if (listMedia.get(i).getType().equals(type)) {
                    foundedTypeFromList.add(listMedia.get(i));
                }
            }
        }
        Collections.sort(foundedTypeFromList, new SortByNoOfDownloads());
        return foundedTypeFromList;
    }

    List<MediaEntity> findByTitle(String title) {
        List<MediaEntity> foundedByTitle = new ArrayList<>();
        if (listMedia.size() != 0) {
            for (int i = 0; i < listMedia.size(); i++) {
                if (listMedia.get(i).getTitle().equals(title)) {
                    foundedByTitle.add(listMedia.get(i));
                }
            }
        }
        Collections.sort(foundedByTitle, new SortByNoOfDownloads());
        return foundedByTitle;
    }

    List<MediaEntity> findByNoOfDownloads(int min, int max) {
        List<MediaEntity> foundedByNoOfDownloads = new ArrayList<>();
        if (listMedia.size() != 0) {
            for (int i = 0; i < listMedia.size(); i++) {
                int noOfDownloads = listMedia.get(i).getNoOfDownloads();
                if (noOfDownloads >= min && noOfDownloads <= max) {
                    foundedByNoOfDownloads.add(listMedia.get(i));
                }
            }
        }
        Collections.sort(foundedByNoOfDownloads, new SortByNoOfDownloads());
        return foundedByNoOfDownloads;
    }

    void updateDownloads(String title, int downloads) {
        if (listMedia.size() != 0) {
            for (int i = 0; i < listMedia.size(); i++) {
                if (listMedia.get(i).getTitle().equals(title)) {
                    listMedia.get(i).setNoOfDownloads(downloads);
                }
            }
        }
    }
}
