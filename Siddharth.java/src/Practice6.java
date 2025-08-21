
public class Practice6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//Switch case
		int dayNumber = 7;
		switch(dayNumber) {
		case 1:
		 System.out.println("Monday / Oneday");
		 break;
		case 2:
			 System.out.println("Tuesday / Twoday");
			 break;
		case 3:
			 System.out.println("Wednesday / Whatday");
			 break;
		case 4:
			 System.out.println("Thrusday / Thridday");
			 break;
		case 5:
			 System.out.println("Friday / Friyay");
			 break;
		case 6:
			 System.out.println("Saturday / Weekend");
			 break;
		case 7:
			 System.out.println("Sunday / Funday");
			 break;
	    default:
	    	System.out.println("Use DayNumber Between 1 to 7");
		}
		
		
		
		char vowel = 'e';
		switch(vowel) {
		case 'a','e','i','o','u':
			System.out.println("a,e,i,o,u are vowels");
			break;
			default:
				System.out.println("Consonants");
		}
		
		
		//Jump statement: manage the execution based on condition
		//break,continue and return (functions/method)
		//break: stops/terminate the block/loop/body
		int voting = 19;
	//String output = voting > 18? "you can vote" : "you cannot"  ;
	//System.out.println(output);
	
	//int numericals = ;
	//String output = numericals > 0? "it is a positive number" : "it is a negative number" ;
	//System.out.println(output);	
		int evennumber =13;
		String output =  evennumber  %2 == 0? "it is a even number" : "it is a odd number" ;
		System.out.println(output);
		
		
		
		
	}

}
