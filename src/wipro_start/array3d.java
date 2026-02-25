package wipro_start;

public class array3d {

	public static void main(String[] args) {
		        int[][][] array3D = {
		            {
		                {1, 2, 3},
		                {5, 6, 7},
		                {9, 10, 11}
		            }
		        };

		        for (int i = 0; i < array3D.length; i++) {
		            System.out.println("Layer " + i + ":");
		            for (int j = 0; j < array3D[i].length; j++) {
		                for (int k = 0; k < array3D[i][j].length; k++) {
		                    System.out.print(array3D[i][j][k] + " ");
		                }
		                System.out.println();
		            }
		            System.out.println();
		        }
		    }
		}