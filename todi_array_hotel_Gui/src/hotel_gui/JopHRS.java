package hotel_gui;

import javax.swing.JOptionPane;

public class JopHRS {
	
	
	
	static int[][] hotel = new int[7][5];

		    public static void main(String[] args) {

		        int choice;
		        do {
		        	String menu =
		                "==============================\n" +
		                "       HOTEL MANAGEMENT       \n" +
		                "==============================\n" +
		                "1. View Rooms\n" +
		                "2. Check In\n" +
		                "3. Check Out\n" +
		                "4. Exit\n" +
		                "==============================";

		            String input = JOptionPane.showInputDialog(null, menu, "Hotel Menu", JOptionPane.PLAIN_MESSAGE);
		            
		            if (input == null) {
		                JOptionPane.showMessageDialog(null, "Program exited.");
		                System.exit(0);
		            }

		            try {
		                choice = Integer.parseInt(input.trim());
		            } catch (NumberFormatException e) {
		                JOptionPane.showMessageDialog(null, "Invalid input. Enter 1-4.");
		                continue;
		            }

		            switch (choice) {
		                case 1:
		                    viewRooms();
		                    break;
		                case 2:
		                    checkIn();
		                    break;
		                case 3:
		                    checkOut();
		                    break;
		                case 4:
		                    JOptionPane.showMessageDialog(null, "Thank you! Goodbye.");
		                    System.exit(0);
		                    break;
		                default:
		                    JOptionPane.showMessageDialog(null, "Invalid choice. Enter 1-4.");
		            }

		        } while (true);
		    }

		    static void viewRooms() {
		        StringBuilder display = new StringBuilder();

		        display.append("========================================\n");
		        display.append("            ROOM STATUS                 \n");
		        display.append("========================================\n");
		        display.append("  [O] = Occupied   [ ] = Available      \n");
		        display.append("========================================\n");

		        display.append("        Room1  Room2  Room3  Room4  Room5\n");
		        display.append("       -----------------------------------\n");

		        for (int floor = 0; floor < 7; floor++) {
		            display.append("Floor ").append(floor + 1).append(" |");

		            for (int room = 0; room < 5; room++) {
		                if (hotel[floor][room] == 1) {
		                    display.append("  [x] ");  
		                } else {
		                    display.append("  [ ] "); 
		                }
		            }
		            display.append("\n");
		        }

		        display.append("========================================\n");

		        JOptionPane.showMessageDialog(null, display.toString(), "View Rooms", JOptionPane.INFORMATION_MESSAGE);
		    }

		    static void checkIn() {

		        int floor = getFloor();
		        if (floor == -1) return; 

		        int room = getRoom();
		        if (room == -1) return; 

		        if (hotel[floor][room] == 1) {
		            JOptionPane.showMessageDialog(
		                null,
		                "Floor " + (floor + 1) + ", Room " + (room + 1) + " is already OCCUPIED!\n" +
		                "Please choose a different room.",
		                "Room Occupied",
		                JOptionPane.WARNING_MESSAGE);
		            return;
		        }

		        hotel[floor][room] = 1;
		        JOptionPane.showMessageDialog(
		            null,
		            "✔ Check In Successful!\n\n" +
		            "Floor  : " + (floor + 1) + "\n" +
		            "Room   : " + (room + 1)  + "\n" +
		            "Status : OCCUPIED",
		            "Check In",
		            JOptionPane.INFORMATION_MESSAGE);
		    }

		    static void checkOut() {

		        int floor = getFloor();
		        if (floor == -1) return;

		        int room = getRoom();
		        if (room == -1) return; 
		        if (hotel[floor][room] == 0) {
		            JOptionPane.showMessageDialog(
		                null,
		                "Floor " + (floor + 1) + ", Room " + (room + 1) + " is already AVAILABLE!\n" +
		                "No guest to check out.",
		                "Room Available",
		                JOptionPane.WARNING_MESSAGE);
		            return;
		        }

		        hotel[floor][room] = 0;
		        JOptionPane.showMessageDialog(
		            null,
		            "✔ Check Out Successful!\n\n" +
		            "Floor  : " + (floor + 1) + "\n" +
		            "Room   : " + (room + 1)  + "\n" +
		            "Status : AVAILABLE",
		            "Check Out",
		            JOptionPane.INFORMATION_MESSAGE);
		    }

		    static int getFloor() {
		        while (true) {
		            String input = JOptionPane.showInputDialog(
		                null,
		                "Enter Floor Number (1-7):",
		                "Select Floor",
		                JOptionPane.QUESTION_MESSAGE);

		            if (input == null) {
		                JOptionPane.showMessageDialog(null, "Cancelled. Returning to menu.");
		                return -1;
		            }
		            if (input.trim().isEmpty()) {
		                JOptionPane.showMessageDialog(null, "Floor cannot be empty. Try again.");
		                continue;
		            }
		            try {
		                int floor = Integer.parseInt(input.trim());
		                if (floor >= 1 && floor <= 7) return floor - 1;
		                JOptionPane.showMessageDialog(null, "Please enter a floor between 1 and 7.");
		            } catch (NumberFormatException e) {
		                JOptionPane.showMessageDialog(null, "Invalid input. Enter a number from 1 to 7.");
		            }
		        }
		    }

		    static int getRoom() {
		        while (true) {
		            String input = JOptionPane.showInputDialog(
		                null,
		                "Enter Room Number (1-5):",
		                "Select Room",
		                JOptionPane.QUESTION_MESSAGE);

		            if (input == null) {
		                JOptionPane.showMessageDialog(null, "Cancelled. Returning to menu.");
		                return -1;
		            }
		            if (input.trim().isEmpty()) {
		                JOptionPane.showMessageDialog(null, "Room cannot be empty. Try again.");
		                continue;
		            }
		            try {
		                int room = Integer.parseInt(input.trim());
		                if (room >= 1 && room <= 5) return room - 1; 
		                JOptionPane.showMessageDialog(null, "Please enter a room between 1 and 5.");
		            } catch (NumberFormatException e) {
		                JOptionPane.showMessageDialog(null, "Invalid input. Enter a number from 1 to 5.");
		            }
		        }
		    }
		}
