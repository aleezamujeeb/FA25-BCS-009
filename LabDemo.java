public class LabDemo{
	public static void main(String[] args){
		
Date d1 = new Date(2,3,2026);
Date d2 = new Date(5,3,2026);
Lab l1 = new Lab("CUI","Computer Science","A","OOP Lab", 34);
Lab l2 = new Lab("CUI","Software Engineering","B","Programming Lab", 50, 42, d1);
Lab l3 = new Lab(l1);
Lab l4 = new Lab("CUI","Computer Engineering","C","Computer Networks Lab", 45, 35, d2);
l2.bookComputer(38);
l4.cancelBooking(5);
System.out.println("Are l1 and l3 are equal? ");
l1.equals(l3);

//System.out.println(------------------LAB DETAILS l1-----------------);
//System.out.println(-------------------------------------------------);
System.out.println(l1);
//System.out.println(-------------------------------------------------);
System.out.println();
//System.out.println(------------------LAB DETAIL l2------------------);
//System.out.println(-------------------------------------------------);
System.out.println(l2);
//System.out.println(-------------------------------------------------);
System.out.println(l3);
//System.out.println(------------------LAB DETAIL l3------------------);
//System.out.println(-------------------------------------------------);
System.out.println(l4);
//System.out.println(-------------------------------------------------);
System.out.println("Total number of created lab objects are: ",  counter);
	}
}