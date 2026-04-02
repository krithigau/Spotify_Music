package repository;

import model.Songs;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class SongsRepository {
   public static HashMap<String, Songs> songsDB=new HashMap<>();
//    public void addSongs(Songs songs) {
//        songsDB.put(songs.getSongId(),songs);
//    }
//    public Songs fetchMusic(String id){
//        return songsDB.get(id);
//    }
//    public boolean exists(String id){
//        return songsDB.containsKey(id);
//    }
//    public List<Songs> getAllSongs() {
//        return new ArrayList<>(songsDB.values());
//    }




    /*








    public List<Song> findByArtist(String artist) {
        List<Song> result = new ArrayList<>();

        for (Song song : songDB.values()) {
            if (song.getArtist().toLowerCase().contains(artist.toLowerCase())) {
                result.add(song);
            }
        }

        return result;
    }

    // Find by genre
    public List<Song> findByGenre(String genre) {
        List<Song> result = new ArrayList<>();

        for (Song song : songDB.values()) {
            if (song.getGenre().toLowerCase().contains(genre.toLowerCase())) {
                result.add(song);
            }
        }

        return result;
    }
    */
}
