public class prg5 {
    public static void main(String[] a) {
        String d="1011", k="1011";
        String t=d+"000";
        char arr[]=t.toCharArray();
        int i,j;

        for(i=0;i<d.length();i++){
            if(arr[i]=='1'){
                for(j=0;j<k.length();j++)
                    arr[i+j]=(arr[i+j]==k.charAt(j))?'0':'1';
            }
        }

        System.out.println("CRC: "+new String(arr).substring(d.length()));
    }
}