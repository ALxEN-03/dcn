public class prg3 {
    public static void main(String[] a) {
        String d="1011";
        int c=0,i;

        for(i=0;i<d.length();i++)
            if(d.charAt(i)=='1') c++;

        if(c%2==0) System.out.println(d+" is Even");
        else System.out.println(d+" is Odd");
    }
}

