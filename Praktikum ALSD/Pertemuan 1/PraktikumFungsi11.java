public class PraktikumFungsi11 {

    int hargaAglonema = 75000;
    int hargaKeladi = 50000;
    int hargaAlocasia = 60000;
    int hargaMawar = 10000;

    int kurangAglonema = 1;
    int kurangKeladi = 2;
    int kurangAlocasia = 0;
    int kurangMawar = 5;

    int[][] stokBunga = {
        {10, 5, 15, 7},   
        {6, 11, 9, 12},  
        {2, 10, 10, 5},   
        {5, 7, 12, 9}      
    };

  String[] cabang = {"RoyalGarden 1", "RoyalGarden 2", "RoyalGarden 3", "RoyalGarden 4"};

    public void hitungPendapatan() {
        System.out.println("Pendapatan Setiap Cabang Jika Semua Bunga Terjual:");
        for (int i = 0; i < stokBunga.length; i++) {
            int pendapatan = (stokBunga[i][0] * hargaAglonema) +
                             (stokBunga[i][1] * hargaKeladi) +
                             (stokBunga[i][2] * hargaAlocasia) +
                             (stokBunga[i][3] * hargaMawar);
            System.out.println(cabang[i] + " : Rp " + pendapatan);
        }
    }

    public void kurangiStok() {
        System.out.println("\nStok Bunga Setelah Dikurangi Bunga yang Mati:");
        for (int i = 0; i < stokBunga.length; i++) {
            stokBunga[i][0] -= kurangAglonema;
            stokBunga[i][1] -= kurangKeladi;
            stokBunga[i][2] -= kurangAlocasia;
            stokBunga[i][3] -= kurangMawar;
            System.out.printf("%s -> Aglonema: %d, Keladi: %d, Alocasia: %d, Mawar: %d\n",
                    cabang[i], stokBunga[i][0], stokBunga[i][1], stokBunga[i][2], stokBunga[i][3]);
        }
    }
    public static void main(String[] args) {
        PraktikumFungsi11 royalGarden = new PraktikumFungsi11();
        royalGarden.hitungPendapatan();
        royalGarden.kurangiStok();
    }
}
