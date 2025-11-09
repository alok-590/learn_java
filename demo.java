
import java.beans.IntrospectionException;
import java.lang.reflect.InaccessibleObjectException;




public class demo {

    public static void main(String[] args) throws InterruptedException  {
       m1();
    }

    public static void m1() throws InterruptedException{
        m2();
        }

        public static void m2() throws InterruptedExceptioncls{
 System.out.println(10/0);
 Thread.sleep(500);
        
        }
}
