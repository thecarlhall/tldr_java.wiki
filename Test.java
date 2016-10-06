public class Test {
  public static void main(String[] argv) {
    java.util.Random rand = new java.util.Random();
    int max = 10;
    long sum = 0;

    for (int i = 0; i < max; i++) {
      int data = rand.nextInt(256);
      int t = (data - 128) >> 31;
      sum += ~t & data;

      String msg = String.format("data: %d [%s], data-128: %d [%s], t: %d [%s], ~t: %d",
          data, Integer.toBinaryString(data), data - 128, Integer.toBinaryString(data - 128), t, Integer.toBinaryString(t), ~t);
      System.out.println(msg);
    }
  }
}
