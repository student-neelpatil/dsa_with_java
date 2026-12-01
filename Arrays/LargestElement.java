package Arrays;

public class LargestElement {
    

    public static String Largest(int [] arr){
         String [] s=new String[arr.length];

         //converting integer to  string array
        for(int i=0;i<arr.length;i++){
          s[i]=String.valueOf(arr[i]);
        }
      
        //converting string array to largest string
        
        String str=new String();

        String largest;
        int idx;

        for(int i=0;i<arr.length;i++){
            largest=s[i];
            idx=i;
            for(int j=i+1;j<arr.length;j++){
                if((s[j]+largest).compareTo(largest+s[j])>0){
                    largest=s[j];
                    idx=j;
                   // swap(largest,s[j+1]);


                }
            }
         
          //swap(s[i],s[idx]); 
          String temp=s[idx];
          s[idx]=s[i];
          s[i]=temp;
        }

        str=String.join("",s);




        return str;
    }
    
    public static void main(String[] args) {
        int [] arr={3,40,54,5,9};
        System.out.println(Largest(arr));
    }

}
