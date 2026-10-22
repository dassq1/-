package code9_09;

public class ParamScope {
	public static void main(String args[]) {
		int k,i=3,j=4;
		k=i+j;
		System.out.println("在复合块外输出k="+k);//7
		{
			float f;
			f=j+4.5F;
			i++;
			System.out.println("在复合块内输出f="+f);//f=8.5
			System.out.println("在复合块内输出k="+k);//k=7
		}
		System.out.println("在复合块外输出i="+i);//i=4
		
		
	}

}
