/* create a array of object class and store values in it of different data types*/

public class ObjectClassArray
{
	public static void main(String x[])
	{
		Object obj[] = new Object[6];
		obj[0] = 45;
		obj[1] = "ABC";
		obj[2] = 'a';
		obj[3] = 6.23f;
		obj[4] = 3.6547;
		obj[5] = true;

		for(Object o : obj)
		{
			System.out.println(o);
		}
	}
}