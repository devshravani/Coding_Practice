public class HallowButterflyPattern {
    public static void main(String[] args) {
        int n=6; // n is for we dividing it by half
        //upper half
        for (int i=1;i<=n;i++)
        {
            //left wing
            for(int j=1;j<=i;j++)
            {
                if (j==1 || j==i )
                {
                System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            //space
            for(int j=1; j<=2*(n-i);j++)
            {
                System.out.print(" ");
            }
            //right wing
            for(int j=1;j<=i;j++)
            {
                if(j==1 || j==i)
                {
                System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
        //lower half
        for(int i=n;i>=1;i--)
        {
            // Left stars
            for (int j = 1; j <= i; j++) {
                if(j==1 || j==i)
                {
                System.out.print("*");
                }
                else
                {
                System.out.print(" ");
                }
            }

            // Middle spaces
            for (int j = 1; j <= 2 * (n - i); j++) {
                System.out.print(" ");
            }

            // Right stars
            for (int j = 1; j <= i; j++) {

                if(j==1 || j==i)
                {
                System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }

            System.out.println();
        }
        }

    }
