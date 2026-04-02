package service;

import model.Songs;
import model.User;

import java.util.*;

import static repository.SongsRepository.songsDB;
import static repository.UserRepository.userDB;

public class UserService {
    SongService songService=new SongService();
    Scanner sc=new Scanner(System.in);
    public void execute(){
        while(true) {
            System.out.println("Choose any one:");
            System.out.println("1.View trending songs");
            System.out.println("2.Fetch music data");
            System.out.println("3.Search by artist");
            System.out.println("4.Fetch by genre");
            System.out.println("5.Exit");
            int option = sc.nextInt();
            switch (option) {
                case 1:{
                    Map<String,Songs> songs=new HashMap<>();
                    songs=songService.getAllSongs();
                    songs.forEach((key, value) -> System.out.println("Song Id: " + key + ", Song Name: " + value.getTitle()));
                    break;
                }
                case 2:{
                    String id=sc.next();
                    System.out.println(songService.fetchMusic(id));
                    break;
                }
                case 3:{
                    String inp=sc.next();
                    List<Songs> result =new ArrayList<>(songService.searchByArtist(inp));
                    for(Songs songs:result){
                        System.out.println(songs.getTitle());
                    }
                    break;
                }
                case 4: {
                    System.out.println("Enter genre to search:");
                    String genreReq = sc.next();
                    List<Songs> results = songService.fetchByGenre(genreReq);

                    if (results.isEmpty()) {
                        System.out.println("No songs found in this genre.");
                    } else {
                        System.out.println("--- " + genreReq.toUpperCase() + " SONGS ---");
                        for (Songs s : results) {
                            System.out.println(s.getSongId() + ": " + s.getTitle() + " by " + s.getArtist());
                        }
                    }
                    break;
                }
                case 5:break;
            }
            break;
        }
    }
    public void addUsers(User user) {
        userDB.put(user.getUserId(),user);
    }
}
