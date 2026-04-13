import java.util.ArrayList;
import java.util.Arrays;

public class exercise2 {
    
    public static void main(String[] args) {
        String searchString = "5336579987-Alya 5799541234:Allen";
        String regex1 = "[a-zA-Z:-]+";
        //String regex2 = "[0-9-:]";
        String regex2 = "[0-9-:]+";
        //splits around letters, dash and colon
        String[] result1 = searchString.split( regex1 );
        System.out.println( Arrays.toString( result1 ) );
        //splits around digits, dash, colon
        String[] result2 = searchString.split( regex2 );
        System.out.println( Arrays.toString( result2 ) );
    }

}
