public class prg2 {
    public static void main(String[] a) {
        String d="AFE", s="", ds="";
        int i;

        for(i=0;i<d.length();i++){
            char c=d.charAt(i);
            if(c=='F'||c=='E') s+='E';
            s+=c;
        }
        System.out.println(s);

        for(i=0;i<s.length();i++){
            if(s.charAt(i)=='E') i++;
            ds+=s.charAt(i);
        }
        System.out.println(ds);
    }
}