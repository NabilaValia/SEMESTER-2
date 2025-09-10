class Mahasiswa11 {
    public String nim;
    public String nama;
    public String programStudi;
    public float ipk;

    public Mahasiswa11(String nim, String nama, String programStudi, float ipk) {
        this.nim = nim;
        this.nama = nama;
        this.programStudi = programStudi;
        this.ipk = ipk;
    }
    public void cetakData11() {
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Program Studi: " + programStudi);
        System.out.println("IPK          : " + ipk);
        System.out.println();
    }
}

class DataMahasiswa11 {
    public void dataSemuaMahasiswa(Mahasiswa11[] arrayOfMahasiswa) {
        for (Mahasiswa11 mhs : arrayOfMahasiswa) {
            mhs.cetakData11();
        }
    }
    public void jumlahMahasiswaPerProdi(Mahasiswa11[] arrayOfMahasiswa) {
        int sib = 0, ti = 0, mi = 0;
        for (Mahasiswa11 mhs : arrayOfMahasiswa) {
            switch (mhs.programStudi) {
                case "SIB":
                    sib++;
                    break;
                case "TI":
                    ti++;
                    break;
                case "MI":
                    mi++;
                    break;
            }
        }
        System.out.println("Jumlah Mahasiswa SIB: " + sib);
        System.out.println("Jumlah Mahasiswa TI : " + ti);
        System.out.println("Jumlah Mahasiswa MI : " + mi);
    }
    public void ipkTertinggiPerProdi(Mahasiswa11[] arrayOfMahasiswa) {
        float maxSib = 0, maxTi = 0, maxMi = 0;
        Mahasiswa11 mhsMaxSib = null, mhsMaxTi = null, mhsMaxMi = null;

        for (Mahasiswa11 mahasiswa : arrayOfMahasiswa) {
            if (mahasiswa.programStudi.equalsIgnoreCase("SIB") && mahasiswa.ipk > maxSib) {
                maxSib = mahasiswa.ipk;
                mhsMaxSib = mahasiswa;
            } else if (mahasiswa.programStudi.equalsIgnoreCase("TI") && mahasiswa.ipk > maxTi) {
                maxTi = mahasiswa.ipk;
                mhsMaxTi = mahasiswa;
            } else if (mahasiswa.programStudi.equalsIgnoreCase("MI") && mahasiswa.ipk > maxMi) {
                maxMi = mahasiswa.ipk;
                mhsMaxMi = mahasiswa;
            }
        }
        System.out.println("\nIPK Tertinggi per Program Studi: ");
        if (mhsMaxSib != null) {
            System.out.println("SIB:");
            mhsMaxSib.cetakData11();
        }
        if (mhsMaxTi != null) {
            System.out.println("TI:");
            mhsMaxTi.cetakData11();
        }
        if (mhsMaxMi != null) {
            System.out.println("MI:");
            mhsMaxMi.cetakData11();
        }
    }
}

public class MahasiswaMain11 {
    public static void main(String[] args) {
        Mahasiswa11[] mahasiswa = {
            new Mahasiswa11("20241234557", "Aldo", "SIB", 3.84f),
            new Mahasiswa11("20242345645", "Bayla", "TI", 3.78f),
            new Mahasiswa11("20243456721", "Himari", "MI", 3.90f),
            new Mahasiswa11("20241234589", "Naraya", "SIB", 3.91f),
            new Mahasiswa11("20242345688", "Atisha", "TI", 3.89f),
            new Mahasiswa11("20243456754", "Pablo", "MI", 3.94f),
            new Mahasiswa11("20241234548", "Genawa", "SIB", 3.88f),
            new Mahasiswa11("20242345691", "Lumi", "TI", 3.92f),
            new Mahasiswa11("20243456736", "Belva", "MI", 3.79f),
            new Mahasiswa11("20241234562", "Liam", "SIB", 3.85f)
        };

        DataMahasiswa11 dataMahasiswa = new DataMahasiswa11();
        
        System.out.println("\nData Semua Mahasiswa:");
        dataMahasiswa.dataSemuaMahasiswa(mahasiswa);

        System.out.println("\nJumlah Mahasiswa per Program Studi:");
        dataMahasiswa.jumlahMahasiswaPerProdi(mahasiswa);

        dataMahasiswa.ipkTertinggiPerProdi(mahasiswa);
    }
}
