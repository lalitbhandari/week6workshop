
/**
 * Write a description of class sumArray here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class sumArray
{
    public static void main(String [] args){
        int[] arr={12,23,34,445,67};
        int sum=0;
        for (int i=1; i<arr.length;i++)
        {
            sum +=arr[i];
        }
        System.out.println(sum);
    }
}