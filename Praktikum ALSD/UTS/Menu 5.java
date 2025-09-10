static void cariMahasiswaBerdasarkanNIM() {  
    System.out.print("Masukkan NIM mahasiswa yang dicari: ");  
    String nimCari = scanner.next();  
    boolean found = false;  
    for (Mahasiswa m : mahasiswaList) {  
        if (m.NIM.equals(nimCari)) {  
            System.out.println("Mahasiswa Ditemukan: NIM: " + m.NIM + " | Nama: " + m.nama + " | Prodi: " + m.prodi);  
            found = true;  
            break;  
        }  
    }  
    if (!found) {  
        System.out.println("Mahasiswa tidak ditemukan.");  
    }  
}  