public class FlipkartBPlusTreeDemo {

    public static void main(String[] args) {

        int[] prices = {
                1100,2300,12900,13500,
                14100,14700,15400,16200
        };

        int low = 12000;
        int high = 14800;

        int count = 0;

        System.out.println("Products in Range:");

        for(int p : prices) {

            if(p >= low && p <= high) {
                System.out.println("Price = " + p);
                count++;
            }
        }

        System.out.println();
        System.out.println("Matching Products = " + count);

        System.out.println("Range Scan Completed");
    }
}