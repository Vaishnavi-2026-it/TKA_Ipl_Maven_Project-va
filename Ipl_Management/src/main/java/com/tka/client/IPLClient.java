package com.tka.client;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import com.tka.controller.IPLController;
import com.tka.entity.Player;

public class IPLClient {

    public static void main(String[] args) {

        IPLController controller = new IPLController();

        List<Player> playerList = new ArrayList<>();

        // ================= RCB PLAYERS =================

     // ================= RCB PLAYERS =================

        playerList.add(new Player(101, 18, "Virat Kohli", "RCB", 741, 2));
        playerList.add(new Player(102, 97, "Josh Hazlewood", "RCB", 35, 22));
        playerList.add(new Player(103, 19, "Rajat Patidar", "RCB", 420, 0));
        playerList.add(new Player(104, 32, "Phil Salt", "RCB", 390, 0));
        playerList.add(new Player(105, 10, "Liam Livingstone", "RCB", 280, 6));
        playerList.add(new Player(106, 45, "Jitesh Sharma", "RCB", 210, 0));
        playerList.add(new Player(107, 7, "Krunal Pandya", "RCB", 180, 12));
        playerList.add(new Player(108, 12, "Bhuvneshwar Kumar", "RCB", 30, 18));
        playerList.add(new Player(109, 88, "Yash Dayal", "RCB", 15, 16));
        playerList.add(new Player(110, 56, "Tim David", "RCB", 250, 0));
        playerList.add(new Player(111, 25, "Suyash Sharma", "RCB", 20, 10));
        
        
        
        playerList.add(new Player(112, 23, "Ajinkya Rahane", "KKR", 467, 0));
        playerList.add(new Player(113, 74, "Rinku Singh", "KKR", 389, 0));
        playerList.add(new Player(114, 12, "Sunil Narine", "KKR", 276, 18));
        playerList.add(new Player(115, 35, "Andre Russell", "KKR", 312, 16));
        playerList.add(new Player(116, 19, "Venkatesh Iyer", "KKR", 421, 0));
        playerList.add(new Player(117, 17, "Quinton de Kock", "KKR", 365, 0));
        playerList.add(new Player(118, 8, "Ramandeep Singh", "KKR", 142, 2));
        playerList.add(new Player(119, 25, "Varun Chakravarthy", "KKR", 28, 21));
        playerList.add(new Player(120, 55, "Harshit Rana", "KKR", 20, 19));
        playerList.add(new Player(121, 30, "Anrich Nortje", "KKR", 12, 17));
        playerList.add(new Player(122, 18, "Moeen Ali", "KKR", 155, 8));
        
        
        playerList.add(new Player(123, 77, "Shubman Gill", "GT", 650, 0));
        playerList.add(new Player(124, 5, "Sai Sudharsan", "GT", 580, 0));
        playerList.add(new Player(125, 63, "Jos Buttler", "GT", 470, 0));
        playerList.add(new Player(126, 33, "Rahul Tewatia", "GT", 210, 4));
        playerList.add(new Player(127, 21, "Washington Sundar", "GT", 185, 10));
        playerList.add(new Player(128, 98, "Rashid Khan", "GT", 120, 22));
        playerList.add(new Player(129, 14, "Mohammed Siraj", "GT", 35, 20));
        playerList.add(new Player(130, 19, "Prasidh Krishna", "GT", 18, 24));
        playerList.add(new Player(131, 7, "Kagiso Rabada", "GT", 25, 18));
        playerList.add(new Player(132, 44, "Sherfane Rutherford", "GT", 265, 1));
        playerList.add(new Player(133, 11, "Shahrukh Khan", "GT", 190, 0));

        
        playerList.add(new Player(134, 63, "Sanju Samson", "RR", 520, 0));
        playerList.add(new Player(135, 19, "Yashasvi Jaiswal", "RR", 610, 0));
        playerList.add(new Player(136, 41, "Riyan Parag", "RR", 430, 4));
        playerList.add(new Player(137, 25, "Dhruv Jurel", "RR", 295, 0));
        playerList.add(new Player(138, 99, "Shimron Hetmyer", "RR", 310, 0));
        playerList.add(new Player(139, 8, "Wanindu Hasaranga", "RR", 145, 17));
        playerList.add(new Player(140, 56, "Jofra Archer", "RR", 22, 19));
        playerList.add(new Player(141, 17, "Sandeep Sharma", "RR", 16, 18));
        playerList.add(new Player(142, 9, "Maheesh Theekshana", "RR", 12, 15));
        playerList.add(new Player(143, 27, "Tushar Deshpande", "RR", 15, 14));
        playerList.add(new Player(144, 10, "Nitish Rana", "RR", 340, 0));
        // ================= INSERT =================

        for (Player p : playerList) {

            boolean ack = controller.addPlayer(p);

            if (ack) {
                System.out.println(p.getPname() + " Inserted Successfully");
            } else {
                System.out.println(p.getPname() + " Insertion Failed");
            }
        }

        Scanner sc = new Scanner(System.in);

        

        while(true) {

            System.out.println("\n========== IPL MANAGEMENT ==========");
            System.out.println("1.Display All Players");
            System.out.println("2.Update Player");
            System.out.println("3.Delete Player");
            System.out.println("4.Search By Team");
            System.out.println("5.Search By Id");
            System.out.println("6.Exit");
            

            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();

            switch(choice) {

            case 1:
                List<Player> players = controller.getAllPlayers();

                	for(Player p : players) {

                		System.out.println(p);

}
                break;

            case 2:
            	
            	System.out.print("Enter Player ID to Update : ");
            	int pid = sc.nextInt();

            	System.out.print("Enter New Jersey No : ");
            	int jersey = sc.nextInt();

            	sc.nextLine();

            	System.out.print("Enter New Name : ");
            	String name = sc.nextLine();

            	System.out.print("Enter Team : ");
            	String team = sc.nextLine();

            	System.out.print("Enter Runs : ");
            	int runs = sc.nextInt();

            	System.out.print("Enter Wickets : ");
            	int wickets = sc.nextInt();

            	Player p = new Player(pid,jersey,name,team,runs,wickets);

            	boolean ack = controller.updatePlayer(p);

            	System.out.println(ack ? "Updated Successfully" : "Update Failed");
            	
            	break;
            	
            case 3:
            	System.out.print("Enter Player ID : ");

            	int pid1 = sc.nextInt();

            	boolean ack1 = controller.deletePlayer(pid1);

            	System.out.println(ack1 ? "Deleted Successfully" : "Deletion Failed");
            
                break;

            case 4:
            	
            	sc.nextLine();

            	System.out.print("Enter Team Name : ");

            	String team1 = sc.nextLine();

            	List<Player> list = controller.getPlayersByTeam(team1);

            	for(Player p1 : list) {

            	    System.out.println(p1);

            	}
                break;

            case 5:
            	
            	System.out.print("Enter Player ID : ");

            	int searchpid = sc.nextInt();

            	Player p1 = controller.searchPlayerById(searchpid);

            	if(p1 != null) {

            	    System.out.println(p1);

            	}
            	else {

            	    System.out.println("Player Not Found");

            	}
                break;

           

            case 6:
                System.exit(0);

            default:
                System.out.println("Invalid Choice");
            }

        }
    }
}