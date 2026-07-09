package arrays;

import java.util.Scanner;

public class LibraryBookTracker {

	public static void main(String[] args) {
		int searchId;
		boolean found = false;
		Scanner sc = new Scanner(System.in);
		int[] BookId = {101,102,103,104,105,106,107,108,109,110};
		String BookName[] = {"The Kite Runner","Beloved","Wolf Hail","Paris","Power","Catch-22","Catcher","Lolita","Pearl","1984"};
		
		//DISPLAY BOOK LIST
		for(int i=0 ;i<BookId.length;i++) {
			System.out.println("|  "+BookId[i]+"  |  "+BookName[i]+"  |");
		}
		
		//Search Book
		System.out.print("Enter the Book id   :");
		searchId = sc.nextInt();
		for(int i=0;i<BookId.length;i++) {
			if(searchId == BookId[i]) {
				System.out.println("|  "+BookId[i]+"  |  "+BookName[i]+"  |");
				found = true;
				break;
			}
		}
		if(!found) {
			System.out.println("Book Id not found !!!");

		}
		
sc.close();
	}

}
