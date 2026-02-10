/*Question 2: Product Prices
You are given an array of product objects.
Each product has a name and a price.
const products = [
  { name: "Pen", price: 10 },
  { name: "Notebook", price: 50 },
  { name: "Bag", price: 500 }
];
Task
 Find and print the total price of all products.
*/

import java.util.Scanner;
public class Q2
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		Product products[] = new Product[3];
		for(int i=0;i<products.length;i++)
		{
			System.out.println("Enter data for product : "+(i+1));
			products[i] = new Product();
			System.out.println("Enter product name.");
			products[i].setName(sc.nextLine());
			System.out.println("Enter product price.");
			products[i].setPrice(sc.nextInt());
			sc.nextLine();
		}

		//calculating the total price of all products.
		int sum = 0;
		for(int i=0;i<products.length;i++)
		{
			sum = sum + products[i].getPrice();
		}
		System.out.println("Total price of all products is : "+sum);
		sc.close();
		
	}
}

class Product
{
	private String name;
	private int price;

	//getters and setters
	public void setName(String name)
	{
		this.name = name;
	}
	public String getName()
	{
		return name;
	}

	public void setPrice(int price)
	{	
		this.price = price;
	}
	public int getPrice()
	{
		return price;
	}
}