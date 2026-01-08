import java.util.Scanner;
public class TwoNumber
{
	public static void main(String[] args) 
	{
	     char c;
	     int firstnum,secondnum,output=0;
	     Scanner Scanner = new Scanner (System.in);
	     System.out.println("enter +for addition,-for subtraction,*for multiplication,/for division and %for modulus:");
	     c= Scanner.next().charAt(0);
		System.out.println("enter the first num:");
		firstnum = Scanner.nextInt();
		System.out.println("enter the second num:");
		secondnum = Scanner.nextInt();
		switch (c)
		{
		     case '+':
		          output = firstnum + secondnum;
		          break;
		      case '-':
		          output = firstnum - secondnum;
		          break;
		      case '*':
		          output = firstnum * secondnum;
		          break;
		      case '/':
		          output = firstnum / secondnum;
		          break;
		      case '%':
		          output = firstnum % secondnum;
		          break;
		    default:
		    System.out.println("please enter a valid symbol!!");
		    return;
		    }
	}
}