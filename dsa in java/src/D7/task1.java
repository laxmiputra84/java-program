package D7;

public class task1 {
    public static void main(String[] args) {
        int[][] coustomers = {
                {1, 2, 3},
                {3, 2, 1}
        };

        int max = 0;
        for (int i = 0; i < coustomers.length; i++) {
            int sum = 0;
            for (int j = 0; j < coustomers[i].length; j++) {
                sum += coustomers[i][j];
            }
                if (sum > max) {
                   max=sum;
                    System.out.println(max);
                }

            }
        }
    }

