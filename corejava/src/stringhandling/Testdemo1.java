package stringhandling;

public class Testdemo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//          String s1 = "java";
//          String s2 = new String("java");
//          String s3 = s2.intern();
//          System.out.println(s1 == s2);
//          System.out.println(s1.equalsIgnoreCase(s2));
//          System.out.println(System.identityHashCode(s1));
//          System.out.println(System.identityHashCode(s2));
//          System.out.println(System.identityHashCode(s3));
//          
          String s1 = "hello";
          String s2 = "hel";

          String s3 = s2 + "lo";

          System.out.println(s1 == s3);
          System.out.println(s1.equals(s3));
	}

}
