
/**
 * Write a description of class minNum here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class minNum
{
    public static void main(String [] args){
        int[] arr={12,23,44,45,67,78,9,3};
        int min=arr[0];
        for (int i=1; i<arr.length; i++)
        {
            if(arr[i]<min){
                min=arr[i];
            }
        }
        System.out.println(+min);
    }
}