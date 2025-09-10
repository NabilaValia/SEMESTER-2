static void tampilMataKuliah() {  
    System.out.println();
    System.out.println("Daftar Mata Kuliah:");  
    for (MataKuliah mk : mataKuliahList) {  
        System.out.println("Kode MK: " + mk.kodeMK + " | Nama: " + mk.namaMK + " | SKS: " + mk.sks);  
    }  
}  