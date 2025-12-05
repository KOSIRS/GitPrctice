import java.util.Arrays;
import java.util.Scanner;

public class PrepInstaBasicCodes {
	Scanner sc = new Scanner(System.in);
	public void evenOddNumebrs() 
	{
		System.out.println("Please enter required number");
		int a = sc.nextInt();
		if (a%2 == 0)
		{
			System.out.println("It is a even Number "+ a );
		}
		else
		{
		System.out.println("It is a odd Number "+ a);
		}
	}
	void firstNnaturalNumebres()
	{
		System.out.println("Please enter required numbers");
		int n = sc.nextInt();
		int sum = 0;
		for (int i=0;i<=n;i++)
		{
			sum = sum+i;
		}
		System.out.println("The sum of given "+ n + " Natural Numbers is "+ sum);
	}
	void Sum_of_the_Numbers_in_a_Given_Interval()
	{
		System.out.println("Please enter required lower boundary value");
		int lowerBoundary = sc.nextInt();
		System.out.println("Please enter required Upper boundary value");
		int upperBoundary = sc.nextInt();
		int sum =0;
		for (int i = lowerBoundary;i<=upperBoundary;i++ )
		{
			sum = sum + i;
		}
		System.out.println("given numers range sum is "+ sum);
	}
	void largeNumber()
	{
		System.out.println(" Enter 1st Number");
		int num1 = sc.nextInt();
		System.out.println(" Enter 2nd Number");
		int num2 = sc.nextInt();
		if (num1>num2)
		{
			System.out.println("The Gratest numebr is "+ num1);
		}
		else if (num1<num2)
		{
			System.out.println("The Gratest number is "+ num2);
		}
		else
		{
			System.out.println("Both the numebr is same. the number is "+ num1);
		}
	}
	void LargerNumebrIn3Inputs()
	{
		System.out.println(" Enter 1st Number");
		int num1 = sc.nextInt();
		System.out.println(" Enter 2nd Number");
		int num2 = sc.nextInt();
		System.out.println(" Enter 3rd Number");
		int num3 = sc.nextInt();
		if (num1>num2 && num1>num3) {
			System.out.println("The Gratest Numebr is "+ num1);
		}
		else if (num2>num1 && num2>num3) {
			System.out.println("The Gratest Numebr is "+ num2);
		}
		else {
			System.out.println("The Gratest Numebr is "+num3);
		}
		
	}
	void leepYear()
	{
		System.out.println("Please enter the required year");
		int year = sc.nextInt();
		if (year% 400 == 0)
		{
			System.out.println("The given year is leep year "+year);
		}
		else if (year%4 == 0 && year%100 !=0)
		{
			System.out.println("The given year is leep year "+year);
		}
		else {
			System.out.println("The given is not a leep year "+year);
		}
	}
	void primeNumebr()
	{
		System.out.println("Please enter the required year");
		int num = sc.nextInt();
		boolean isPrime = true;
		if (num<2)
		{
			isPrime = false;
		}
		else 
		{
			for(int i=2; i<=num/2;i++)
			{
				if (num%i==0) {
					isPrime =false;
					break;
				}
			}	
		}
		if (isPrime)
		{
			System.out.println(num+" is a prime number ");
		}
		else
		{
			System.out.println(num+" is not a prime number ");
		}
		
	}
	void primeNumebrsInRange()
	{
		System.out.println("Enter the startign numebr ");
		int startNum = sc.nextInt();
		System.out.println("Enter the Ending numebr ");
		int endNum = sc.nextInt();
		for (int num = startNum;num<=endNum;num++)
		{
			boolean isPrime =true;
			if (num<2) {
				isPrime =false;
			}
			else 
			{
				for (int i =2;i<=num/2;i++)
				{
					if (num%i==0)
					{
						isPrime = false;
						break;
					}
					
				}
			}
			if (isPrime)
			{
				System.out.print(num+ " ");
			}
		}
	}
	void sumOfDigitsInNumber()
	{
		System.out.println("Please enter the required numebr ");
		int num = sc.nextInt();
		int sum = 0;
		while (num !=0)
		{
			sum = sum+num%10;
			num = num/10;
		}
		System.out.println("The sum of the digits in the number = "+sum);
	}
	void numReverse()
	{
		System.out.println("Please the enter the required number");
		int inputNum = sc.nextInt();
		int reverse = 0;
		int rem;
		while (inputNum != 0)
		{
			rem = inputNum%10;
			reverse = reverse * 10+rem;
			inputNum = inputNum/10;
		}
		System.out.println("the revrese of the given Number is "+reverse);
	}
	void palindrome()
	{
		System.out.println("Please enter the required NUmber");
		int num = sc.nextInt();
		int reverse = 0;
		int org = num;
		int remaining;
		while (num !=0)
		{
			remaining = num%10;
			reverse = reverse*10+remaining;
			num = num/10;
		}
		System.out.println("reverse of the numebr ="+reverse);
		if (org==reverse)
		{
			System.out.println("The Given Number is a palendrome "+ reverse);
		}
		else {
			System.out.println("It is not a palendrome ");
		}
		
	}
	void paliString() 
	{
		System.out.println("Please enter the required Word");
		String input = sc.next();
		String original = input;
		String out ="";
		for (int i=input.length()-1;i>=0;i--)
		{
			out = out+input.charAt(i);
		}
		System.out.println("Reversed String  = " +out);
		if (original.equalsIgnoreCase(out))
		{
			System.out.println("Given String is a palendrome " + input +" = " +out);
		}
		else
		{
			System.out.println("Given string is not a palendrome "+input +" != " + out);
		}
	}
	void numrev()
	{
		System.out.println("Please enter thte required numbe r");
		int num = sc.nextInt();
		int rev=0;
		int remaining;
		while (num != 0)
		{
			remaining = num%10;
			rev = rev*10+remaining;
			num = num/10;
		}
		System.out.println(rev);
	}
	/**
	 * 
	 */
	void factorial()
	{
		System.out.println("Please enter the required numebr");
		int num = sc.nextInt();
		if (num<0)
		{
			System.out.println("Factorial of the numebr is not exist");
		}
		else if (num == 0 || num == 1)
		{
			System.out.println("Factorial of the numebr = 1");
		}
		else
		{
			int fact =1;
			int i =1;
			while (i<=num)
			{
				fact = fact*i;
				i++;
			}
			System.out.println("Factorial of the "+ num + " is = "+fact);
		}
	}

	void replaceNumber()
	{
		int num = sc.nextInt();
		if (num==0)
		{
			System.out.println("The numebr is "+ 1);
		}
		else
		{
			int result =0;
			int place =1;
			while (num>0)
			{
				int digit = num%10;
				if (digit == 0)
				{
					digit =1;
				}
				result = result+digit*place;
				place = place*10;
				num = num/10;
			}
			System.out.println("Numebr after replacement "+result);
		}
	}
	void replaceNumUsingString()
	{
		String input = sc.next();
		String out ="";
//		char ch = 0;
		for (int i=0;i<=input.length()-1;i++)
		{
			char ch = input.charAt(i);
			if (ch=='0')
			{
				out = out+'1';
			}
			else
			{
				out = out+ch;
			}
		}
		System.out.println(out);
	}
	void prime1()
	{
		int input = sc.nextInt();
		boolean prime =true;
		if (input<2)
		{
			prime = false;
		}
		else
		{
			for (int i =2; i<=input/2;i++)
			{
				if (input%i==0)
				{
					prime =false;
					break;
				}
			}
		}
		if (prime) {
			System.out.println("This is a prime NUmebr "+input);
		}
		else {
			System.out.println("This is not a prime Numebr "+input);
		}
	}
	void prime2()
	{
		System.out.println("Please enter the required number");
		int num = sc.nextInt();
		boolean prime =true;
		if (num<2)
		{
			prime = false;
		}
		else 
		{
			for (int i=2;i<=num/2;i++)
			{
				
				if (num%i==0)
				{
					prime = false;
					break;
				}
				
			}
			
		}
		if (prime)
		{
			System.out.println("Prime Numebr = "+num);
		}
		else
		{
			System.out.println("This is not a Prime Number = "+num);
		}
		
	}
// Arrays 
	//Largest element in an array 
	void largestElementInArray()
	{
		int arr[] = { 12,13,10,16,16,19,36,47,20,18};
		int max =arr[0];
		for(int i=0;i<=arr.length-1;i++)
		{
			if (max<arr[i])
			{
				max = arr[i];
			}
		}
		System.out.println(max);
	}
	void smallElementInArray()
	{
		int [] input = {10,8,7,6,5,16,19,46,32,99,2,33};
		int small = input[0];
		for (int i=0;i<=input.length-1;i++)
		{
			if (small>input[i])
			{
				small = input[i];
			}
		}
		System.out.println(small);
	}
	void smallAndLargeInArray()
	{
		int arr[] = { 10,19,18,15,17,36,49,99,76,35,47,10};
		int small = arr[0];
		int large = arr[0];
		for (int i=0;i<=arr.length-1;i++)
		{
			if (small>arr[i])
			{
				small = arr[i];
			}
			if (large<arr[i])
			{
				large = arr[i];
			}
		}
		System.out.println("Smallest number in the given array is "+small);
		System.out.println("Largest number in the given array is "+large);
	}
	void reverseArray()
	{
		int arr[] = { 1,3,5,7,9,16,23,45,67,89,90};
		int rev[] = {};
		for (int i=arr.length-1;i>=0;i--)
		{
			System.out.print(arr[i]+ " ");
		}
	}
	void sumOfElementsInArray()
	{
		int arr[] = { 1,0,1,1,1,2,1,1,3,1,4,1,1,1,5,1,6,1,7,2,4,2,5,2,6,2,2,-64};
		int sum = 0;
		for (int i=0;i<=arr.length-1;i++)
		{
			sum = sum+arr[i];
		}
		System.out.println("The sum of the nnumebrs in the array = "+ sum);
		
	}
	void firstHalfInAsceAndSecondHalfDesc()
	{
		int arr[] = { 1,6,9,23,4,5,90,30,15,2,7};
		Arrays.sort(arr);
		for (int i =0;i<=(arr.length-1)/2;i++)
		{
			System.out.print(arr[i]+" ");
		}
		for (int i=arr.length-1;i>=(arr.length/2);i--)
		{
//			System.out.println();
			System.out.print(arr[i]+" ");
		}
	}
	void sortArray()
	{
		int arr [] = { 1,9,8,40,36,75,10,15,24,16,10};
		Arrays.sort(arr);
		String out = arr.toString();
//		System.out.println(out);
		for (int abc: arr)
		{
			System.out.print(abc+" ");
		}
	}
	void reperativeElements()
	{
		int arr [] = { 1,9,10,3,7,10,3,6,6,6,5,3,1,9,8};
		int n =arr.length;
//		int count =0;
		for (int i=0;i<=n-1;i++)
		{
			boolean alreadycount = false;
			for (int k=0;k<i;k++)
			{
				if (arr[i]==arr[k]) {
					alreadycount = true;
					break;
				}
			}
			if(alreadycount) {
				continue;
			}
			int freq=1;
			for (int j=i+1;j<=n-1;j++)
			{
				if (arr[i]==arr[j])
				{
					freq++;
//					break;
				}
			}
			System.out.println("Total repeated elements"+ " : "+ arr[i]+" : "+freq);
		}
		
	}
	void primeNumber3()
	{
		System.out.println("Please enter the required number");
		int input = sc.nextInt();
		boolean prime = true;
		if (input<2)
		{
			prime = false;
		}
		for (int i=2;i<=input/2;i++)
		{
//			int fact = input%i;
			if( input %i == 0)
			{
				prime = false;
				break;
			}
			else {
				prime = true;
			}
		}
		if (prime == true)
		{
			System.out.println("This is the Prime Number "+ input);
		}
		else
		{
			System.out.println("This is not the Prime Number "+ input);
		}
	}
	void primeBetwNumbers()
	{
		System.out.println("Please enter the required numebr in this field");
		int inputnum = sc.nextInt();
		System.out.println("Please enter the required upper limit numebr in this field");
		int outputnum =sc.nextInt();
		
		boolean prime= true;
		for (int i = inputnum;i<=outputnum;i++)
		{
			
			if (i<2)
			{
				prime = false;
			}
			else
				{
				for (int j=2;j<=i/2;j++)
				{
					if (i%j==0)
					{
					prime =false;
					break;
					}
					else {
						prime =true;
					}
				}
				}
		if(prime)
		{
			System.out.print(i+" ");
		}
	}}
	void duplicatesInArray()// This method is not working as expected...
	{
		int arr [] = { 1,2,4,3,4,3,2,1,5,7,8,3,5,3,5,2};
		boolean[] printed = new boolean[arr.length]; 
		for (int i=0;i<arr.length;i++)
		{
			if (printed[i]) continue;
			for (int j=i+1;j<arr.length;j++)
			{
				if (arr[i]==arr[j])
				{
					System.out.print(arr[i]+ " ");
					printed[j] = true;
					break;
				}
			}
		}
		
	}
	public static void main(String[] args) {
		PrepInstaBasicCodes obj = new PrepInstaBasicCodes();
//		obj.evenOddNumebrs();
//		obj.firstNnaturalNumebres();
//		obj.Sum_of_the_Numbers_in_a_Given_Interval();
//		obj.largeNumber();
//		obj.LargerNumebrIn3Inputs();
//		obj.leepYear();
//		obj.primeNumebr();
//		obj.primeNumebrsInRange();
//		obj.sumOfDigitsInNumber();
//		obj.numReverse();
//		obj.palindrome();
//		obj.paliString();
//		obj.numrev();
//		obj.factorial();
//		obj.replaceNumber();
//		obj.replaceNumUsingString();
//		obj.prime1();
//		obj.prime2();
		// Arrays
//		obj.largestElementInArray();
//		obj.smallElementInArray();
		obj.smallAndLargeInArray();
//		obj.reverseArray();
//		obj.sumOfElementsInArray();
//		obj.firstHalfInAsceAndSecondHalfDesc();
//		obj.sortArray();
//		obj.primeNumber3();
//		obj.primeBetwNumbers();
//		obj.duplicatesInArray();
		
		
		
		
		
		
		
		
		
		
		
		
		

	}

}
