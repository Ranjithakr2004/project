package logic;

import java.util.Arrays;

public class sample {

	public static void main(String[] args) {
	int[] a= {100,50,10,75,35};
	for(int i=0;i<a.length;i++) {
		for(int j=i+1;j<a.length;j++)
		{
		if(a[i]>a[j]) {
			int x=a[i];
			a[i]=a[j];
			a[j]=x;
		}
		}
	}
	System.out.println(Arrays.toString(a));
	}
}
	


 