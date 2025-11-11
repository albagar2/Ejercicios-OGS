/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author bacia
 */
public class matriz {
    int [][] mm;

    public matriz(int n) {
        
        mm= new int[n][n];
        int i =0;
        int j =(int)n/2;
        
        for (int k = 1; k < n*n; k++) {    
            mm[i][j]= k;
            
            if(k%n==0){
                i++;
            }else{
                
            }
            
            
            
            if(i== 0){
                i = n-1;
            }else{
                i--;    
            }
            
            if(j== 0){
                j = n-1;
            }else{
               j--;    
            }
            
        }
    }

    public int[][] getMm() {
        return mm;
    }

    public void setMm(int[][] mm) {
        this.mm = mm;
    }
    
    
  
}
