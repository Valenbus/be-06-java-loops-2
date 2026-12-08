package ar.edu.utn.frc.tup.piii;

import java.util.Scanner;

/**
 * Loops & Math 2!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        Scanner in = new Scanner(System.in);
        int t = in.nextInt();
        //esto es para recorrer cada query
        for(int i=0;i<t;i++){
            int a = in.nextInt();
            int b = in.nextInt();
            int n = in.nextInt();

            //sum tiene el valor de a para despues ir incrementando A
            int sum = a;
            for (int s = 0; s < n; s++) {
                sum += (int)Math.pow(2, s) * b;
                if (s < n - 1) {
                    System.out.print(sum + " ");
                } else {
                    System.out.print(sum);
                }
            }
            System.out.println();
        }
        in.close();
    }
}


