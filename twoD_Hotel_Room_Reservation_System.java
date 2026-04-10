package roomreserv;

import java.util.Scanner;

public class twoD_Hotel_Room_Reservation_System {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int htl[][] = new int[7][5];
		boolean kpg = true;
		
		do {
			
			System.out.println("==== Hotel_Room_Reservation_System ====\n");
			System.out.print("1. View rooms \n2. Check-in \n3. Check-out \n4. Exit program \nEnter number of choice: ");
			int ch = sc.nextInt();
			
			switch (ch) {
			case 1:
				System.out.println("      ==== Hotel Rooms ====");
				for (int i = 0; i < htl.length; i++){
					System.out.print("Floor " + (7-i) + ": ");
					for (int j = 0; j < htl[i].length; j++) {
						System.out.print("[ " + htl[i][j]+" ]");
					}
					System.out.println();
				}
				break;
			case 2:
				System.out.println("Room Check-in ");
				System.out.print("Enter Floor number: ");
				int flrnum = sc.nextInt();
				
				System.out.print("Enter Room number: ");
				int romnum = sc.nextInt();
				
				if (htl[7 - flrnum][romnum - 1] == 0) {
					htl[7 - flrnum][romnum - 1] = 1;
				} else {
					System.out.println("Room Unavailable!! ");
				}
				break;
				
			case 3:
				System.out.println("Room Check-out ");
				System.out.print("Enter Floor number: ");
				int flornum = sc.nextInt();
				
				System.out.print("Enter Room number: ");
				int roomnum = sc.nextInt();
				
				if (htl[7 - flornum][roomnum - 1] == 1) {
					htl[7 - flornum][roomnum - 1] = 0;
				} 
				System.out.println("Room Checked-out!! ");
				break;
			case 4:
				kpg = false;
				System.out.println("Exiting Program!!! ");
				break;
			}
		}while(kpg);
		sc.close();
	}
}
