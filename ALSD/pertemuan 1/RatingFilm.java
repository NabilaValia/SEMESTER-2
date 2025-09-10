public class RatingFilm {  
    public static void main(String[] args) {  
        int[][] ratings = {  
            {4, 3, 4, 4},  
            {1, 1, 2, 3},  
            {1, 2, 3, 4}  
        };  

        int numFilms = ratings[0].length;  
        int numViewers = ratings.length;  

        double maxAverage = Double.MIN_VALUE;  
        double minAverage = Double.MAX_VALUE;  
        int maxFilmIndex = -1;  
        int minFilmIndex = -1;  

        for (int i = 0; i < numFilms; i++) {  
            int totalRating = 0;  
 
            for (int j = 0; j < numViewers; j++) {  
                totalRating += ratings[j][i];  
            }  

            double average = (double) totalRating / numViewers;  
 
            if (average > maxAverage) {  
                maxAverage = average;  
                maxFilmIndex = i;  
            }  
            if (average < minAverage) {  
                minAverage = average;  
                minFilmIndex = i;  
            }  

            System.out.printf("Rata-rata rating film %d: %.2f\n", i, average);  
        }  
        
        System.out.printf("Film dengan rata-rata rating tertinggi: Film %d (%.2f)\n", maxFilmIndex, maxAverage);  
        System.out.printf("Film dengan rata-rata rating terendah: Film %d (%.2f)\n", minFilmIndex, minAverage);  
    }  
}