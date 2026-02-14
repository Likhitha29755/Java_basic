package abc;
//a Jagged array is a 2D array where each row can have a different number of columns.
import java.util.Arrays;
public class JaggedArray {
	public static void main(String[] args) {
		int[][] jagged=new int[3][];
		jagged[0]=new int[2];
		jagged[1]=new int[4];
		jagged[2]=new int[3];
		
		int value=1;
		for(int i=0;i<jagged.length;i++) {
			for(int j=0;j<jagged[i].length;j++) {
				jagged[i][j]=value++;
			}
		}
		
		for(int i=0;i<jagged.length;i++) {
			System.out.println(Arrays.toString(jagged[i]));
		}
	}
}
/*
class JaggedArray {
    public static void main(String[] args) {

        int arr[][] = new int[3][];

        arr[0] = new int[]{1, 2, 3};
        arr[1] = new int[]{4, 5, 6, 7, 8};
        arr[2] = new int[]{9, 10};

        for(int i = 0; i < arr.length; i++) {
            for(int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }
}
*/