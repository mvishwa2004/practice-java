public class array4 {
    
  public static void main(String[] args) {

    int[][] num = new int[3][3];  // 2D array declaration

    int a = 1;
    int b = 2;
    int c = 3;
    int d = 4;
    int e = 5;
    int f = 6;
    int g = 7;
    int h = 8;
    int k = 9;

    num[0][0] = a;
    num[0][1] = b;
    num[0][2] = c;
    num[1][0] = d;
    num[1][1] = e;
    num[1][2] = f;
    num[2][0] = g;
    num[2][1] = h;
    num[2][2] = k;

    for (int i = 0; i < num.length; i++) {
      System.out.print("[ ");
      for (int j = 0; j < num[i].length; j++) {
        System.out.print(num[i][j] + " ");
      }
      System.out.println("]");
    }
  }
}
