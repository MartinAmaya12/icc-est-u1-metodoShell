public class SortShell {
    public SortShell(){
        System.out.println("Metodo shell ");
        
    }
    
    public void sort(int[] numeros, boolean ase){
        int n = numeros.length;
        for(int gap = n / 2; gap > 0; gap/=2){
            int cambios = 0;
            int comparaciones = 1;
            boolean cambio;
            //Insersion
            for(int i = gap; i< n; i++){
                int temp = numeros[i];
                int j = i;
                comparaciones++;
                while (j >= gap && numeros[j-gap] > temp) {
                    numeros[j] = numeros[j-gap];
                    comparaciones++; 
                    j -= gap;
                    cambios++;
                    cambio=true;
                }
                numeros[j] = temp;
            }
        }
        
    }

}
