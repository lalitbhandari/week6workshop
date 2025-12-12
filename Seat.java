
/**
 * Write a description of class Seat here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class Seat
{
    public static void main (String [] args){
        String[][] seats = new String[2][3];
        seats[0][0] = "lait";
        seats[0][1] = "pranjall";
        seats[0][2] = "sandesh"; 
        seats[1][0] = null;
        seats[1][1] = null;
        seats[1][2] = null;
        for(int i=0; i<seats.length; i++){
            for(int j= 0; j < seats[i].length; j++)
            {
                if(seats[i][j]== null)
                {
                    System.out.print("[Empty]");
                }else{
                    System.out.print(seats[i][j]+"");
                }
                
                    
                }
                System.out.println();
            }
            
        }
        
    }