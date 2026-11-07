import java.util.Scanner;

public class fequencywords {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        System.out.println("enter any repeated sentence:");
        String str = sc.nextLine();
        String[] words = str.split(" ");//words ni split cheyali and strings ni or word ni charector la cheyali
        
        System.out.println("fequency of each word::");
        for (int i = 0;i<words.length;i++)
        {
            
            if (words[i].equals(""))//at this moment the spaces are get negleted or skip
                continue;
            int count = 1;
            
            
            for (int j = i+1;j<words.length;j++)
            {
                if (words[i].equals(words[j])){  // for words equalling we use equals keyword              
                    count++;
                    words[j] ="";
                }
            }
            System.out.println(words[i] + "=" + count);
        }

            
    }
    
}
