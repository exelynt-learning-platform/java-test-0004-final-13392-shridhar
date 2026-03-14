public class Test4 {
    public static void main(String[] args) {
        int n = 4;
        int size = 2 * n - 1;
        int center = size / 2;

        for (int r = 0; r < size; r++) {
            for (int c = 0; c < size; c++) {

                int dr = Math.abs(r - center);
                int dc = Math.abs(c - center);

                int num = 1 + Math.max(dr, dc);

                System.out.print(num + " ");
            }

            if(r < size - 1){
                System.out.println();
            }
        }
    }
}
