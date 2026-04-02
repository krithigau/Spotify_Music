package service;

import model.Songs;

import java.util.*;

import static repository.SongsRepository.songsDB;
//import static repository.UserRepository.userDB;

public class SongService {
    Scanner sc=new Scanner(System.in);
    public void execute(){
        while(true) {
            System.out.println("Choose any one:");
            System.out.println("1.Add songs");
            System.out.println("2.Exit");
            int option = sc.nextInt();
            switch (option) {
                case 1: {
                    System.out.println("Enter song id");
                    String songId = sc.next();
                    System.out.println("Enter song title");
                    String title = sc.next();
                    System.out.println("Enter artist");
                    String artist = sc.next();
                    System.out.println("Enter genre");
                    String genre = sc.next();
                    addSongs(new Songs(songId, title, artist, genre));
                    break;
                }
                case 2:break;
            }
            break;
        }
    }
    public void addSongs(Songs songs) {
        songsDB.put(songs.getSongId(),songs);
    }
    public String fetchMusic(String id){
        if (songsDB.containsKey(id)) {
            Songs song = songsDB.get(id);
            return "Title: " + song.getTitle() + " | Artist: " + song.getArtist() + " | Genre: " + song.getGenre();
        }
        return "Song not found with ID: " + id;
    }
    public List<Songs> searchByArtist(String artist) {
        List<Songs> result = new ArrayList<>();
        for (Songs s : songsDB.values()) {
            if (s.getArtist().equalsIgnoreCase(artist)) {
                result.add(s);
            }
        }
        return result;
    }
    public List<Songs> fetchByGenre(String genre) {
        List<Songs> genreList = new ArrayList<>();

        for (Songs song : songsDB.values()) {
            if (song.getGenre().equalsIgnoreCase(genre)) {
                genreList.add(song);
            }
        }
        return genreList;
    }
    public boolean exists(String id){
        return songsDB.containsKey(id);
    }
    public Map<String,Songs> getAllSongs(){
        return new HashMap<>(songsDB);
    }
}
