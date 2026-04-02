import model.Songs;
import repository.SongsRepository;
import service.SongService;
import service.UserService;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        SongService songService=new SongService();
        UserService userService=new UserService();
        songService.addSongs(new Songs("S1","PERFECT","ED SHEERAN","ROMANCE"));
        songService.addSongs(new Songs("S2","THERE BINA","A R RAHMAN","ROMANCE"));
        songService.addSongs(new Songs("S3","BREAKUP","HIPHOP TAMIZHA","SOUP"));
        songService.addSongs(new Songs("S4","PETTA","ANIRUDH","THRILLER"));
        System.out.println("WELCOME TO SPOTIFY");
        while(true){
            System.out.println("CHOOSE ANY ONE OPTION");
            System.out.println("1.ADMIN");
            System.out.println("2.USER");
            System.out.println("3.Exit");
            int choice=sc.nextInt();
            switch(choice){
                case 1: {
                    songService.execute();
                    break;
                }
                case 2:{
                    userService.execute();
                    break;
                }
                case 3:break;
            }
            break;
        }
    }
}