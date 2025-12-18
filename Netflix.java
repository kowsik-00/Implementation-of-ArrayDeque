
import java.util.Iterator;
import java.util.Scanner;

public class Netflix {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		ArrayDeque<series> Series = new ArrayDeque<>();
		
		System.out.println("Welcome to Netflix   (ArrayDeque is used for store series and episodes)");
		
		series naruto = new series("Naruto Shippuden");
		Series.add(naruto);
		
		naruto.addEpisode("Homecoming");
		naruto.addEpisode("The Akatsuki Makes a Move");
		naruto.addEpisode("The Results of Training");
		naruto.addEpisode("The Jinchuriki of the Sand");
		naruto.addEpisode("The Kazekage Stands Tall");
		naruto.addEpisode("Mission Cleared");
		naruto.addEpisode("Run, Kankuro!");
		naruto.addEpisode("Team Kakashi, Deployed");
		naruto.addEpisode("The Jutsu of the Rogue Ninja");
		naruto.addEpisode("Sealing Jutsu: Nine Phantom Dragons");
		naruto.addEpisode("The Medical Ninja's Student");
		naruto.addEpisode("The Retired Granny’s Determination");
		naruto.addEpisode("The Meeting");
		naruto.addEpisode("Narut0 vs Deidara");
		naruto.addEpisode("The Secret Weapon is Called....");
		naruto.addEpisode("The Secret of Jinchuriki");
		naruto.addEpisode("The Death of Gaara!");
		naruto.addEpisode("Charge Tactic! Button Hook Entry!!");
		naruto.addEpisode("Traps Activate! Team Guy’s Enemy");
		naruto.addEpisode("Hiruko vs. Two Kunoichi");
		naruto.addEpisode("Sasori's Real Face");
		naruto.addEpisode("Chiyo's Secret Skills");
		naruto.addEpisode("Father and Mother");
		naruto.addEpisode("The Third Kazekage");
		naruto.addEpisode("Three Minutes Between Life and Death");
		naruto.addEpisode("Puppet Fight: 10 vs. 100!");
		
		series aether = new series("Legends of Aetherfall");
		Series.add(aether);

		aether.addEpisode("The Crystal of Dawn");
		aether.addEpisode("Call of the Spirit Wolf");
		aether.addEpisode("The Broken Crown");
		aether.addEpisode("Guardians of the North Wind");
		aether.addEpisode("Trial of the Fire Temple");
		aether.addEpisode("The Map of Forgotten Seas");
		aether.addEpisode("Rise of the Sky Raiders");
		aether.addEpisode("Echoes of the Moon Shrine");
		aether.addEpisode("The Frost King's Oath");
		aether.addEpisode("The Final Ember");
		
		series dragonborn = new series("Age of the Dragonborn");
		Series.add(dragonborn);

		dragonborn.addEpisode("Dragonborn: Flame of the Ancients");
		dragonborn.addEpisode("Dragonborn: Shadows of the Sky Realm");
		dragonborn.addEpisode("Dragonborn: Crown of the Wyrm");
		dragonborn.addEpisode("Dragonborn: The Forgotten Peaks");
		dragonborn.addEpisode("Dragonborn: Reign of the Last Dragon");
		
		Outer:while (true) {
			System.out.print("\n--- Menu ---\n1.View Series \n2.Exit \nChoice : ");
			int choice=sc.nextInt();
			sc.nextLine();
			if (choice==2) {
				System.out.println("Thank you for visiting Netflix");
				break Outer;
			}
			else if (choice==1) {
				System.out.println("Series :-");
				Iterator<series> it = Series.iterator();
				int count=1;
				while (it.hasNext()) {
					System.out.println((count++)+". "+it.next());
				}
				
				System.out.print("Enter which series you want : ");
				int seriesNumber=sc.nextInt();
				sc.nextLine();
				if (seriesNumber>Series.size) {
					System.err.println("\nYou entered wrong data");
					continue;
				}
				count=1;
				series s=null;
				it = Series.iterator();
					
				while (it.hasNext()) {
					
					if (count==seriesNumber) {
						s=it.next();
						break;
					} else {
						count++;
					}
				}
				boolean condition=true;
				Episodes:while (true) {
				
					if(condition) {
						String value=s.seeEpisode();
						if (value==null) {
							System.out.println("\nSeries completed.");
							break Episodes;
						}
						System.out.println("\nEpisode "+(s.episodes.front)+" : "+value);
					}
					System.out.print("\n--- Series Menu ---\n1.See Next Episode\n2.leave\nEnter your choies : ");
					int epichoice=sc.nextInt();
					sc.nextLine();
					if(epichoice==2) {
						break Episodes;
					}else if (epichoice==1) {
						condition=true;
					}else {
						condition=false;
						System.err.println("Invalid data Entered.");
					}
					
				}
				
				
				
				
			}else {
				System.err.println("Invalid data Entered.");
			}
		}
		
		
	
	}


}
