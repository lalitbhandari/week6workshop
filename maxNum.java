
/**
 * Write a description of class maxNum here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class maxNum
{ 
    public static void main(String [] args){
        int[] arr={23,45,65,34,45,23};
        int max =arr[0];
        for(int i=1; i<arr.length; i++)
        {
          if(arr[i]>max){
              max=arr[i];
          }
          
        }
        System.out.println(+max);
    }
}