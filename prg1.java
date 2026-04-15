public class prg1 {
    public static void main(String[] a) {
        String d="11111", s="", ds="";
        int c=0,i;

        for(i=0;i<d.length();i++){
            char b=d.charAt(i);
            s+=b;
            if(b=='1'){c++; if(c==5){s+='0'; c=0;}}
            else c=0;
        }
        System.out.println("Stuffed: " + s);

        c=0;
        for(i=0;i<s.length();i++){
            char b=s.charAt(i);
            ds+=b;
            if(b=='1'){c++; if(c==5){i++; c=0;}}
            else c=0;
        }
        System.out.println("Destuffed: " + ds);
    }
}