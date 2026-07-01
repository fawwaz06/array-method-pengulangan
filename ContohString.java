public class ContohString {
    public static void main(String args[]) {
        byte data[] = new byte[6];
        
        data[0] = 64; // Karakter '@'
        data[1] = 65; // Karakter 'A'
        data[2] = 66; // Karakter 'B'
        data[3] = 67; // Karakter 'C'
        data[4] = 68; // Karakter 'D'
        data[5] = 69; // Karakter 'E'
        
        String s1 = "Selamat Pagi";
        String s2 = new String("Good Morning");
        String s3 = new String(data);
        String s4 = new String(data, 2, 3); // Mengambil dari indeks ke-2, sebanyak 3 karakter
        
        System.out.println("s1 = " + s1);
        System.out.println("s2 = " + s2);
        System.out.println("s3 = " + s3);
        System.out.println("s4 = " + s4);
    }
}