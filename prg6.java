public class prg6 {
    public static void main(String[] a) {

        int bucketSize=10, outputRate=4;
        int packets[]={1,2,3,4};
        int stored=0;

        // calculation (hidden logic)
        for(int i=0;i<packets.length;i++){
            if(stored+packets[i] <= bucketSize)
                stored += packets[i];
            else
                stored = bucketSize;

            int sent = Math.min(stored, outputRate);
            stored -= sent;
        }

        // required output format
        System.out.println("Bucket size: "+bucketSize);
        System.out.println("Output rate: "+outputRate);
        System.out.println("Number of packets: "+packets.length);

        System.out.print("Packets: ");
        for(int i:packets) System.out.print(i+" ");
    }
}