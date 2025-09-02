//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    /*
        Find the n term in Look-and-say (Or Count and Say) Sequence. The look-and-say sequence is the sequence of the below integers:
            1, 11, 21, 1211, 111221, 312211, 13112221, 1113213211, next.

            How to find n’th term?

            input

            if(n == 1)
                return 1;
         */

    public static void main(String[] args) {
        var n = 8;
        nterm(n);
    }

    public static String nterm(Integer n){
        var ans = "1";

        // guardian if
        if(n == 1)
            return ans;

        // 4 -> 1, 2, 3, 4
        for(int i = 1 ; i < n; i++){
            ans = calculateTerms(ans);
        }
        System.out.print(" values : " + ans);

        return ans;
    }


    public static String calculateTerms(String term){
        StringBuilder response = new StringBuilder();

        int count = 1;
        for(int j = 1; j < term.length(); j++){

            var lastDigit = term.charAt(j - 1);
            var actualDigit = term.charAt(j);

            if(lastDigit == actualDigit){
                count++;
            }
            else{
                response.append(count);
                response.append(lastDigit);
                count = 1;
            }
        }
        response.append(count);
        response.append(term.charAt(term.length() - 1));

        return response.toString();
    }

}