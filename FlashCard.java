import java.io.*;
import java.util.*;

public class FlashCard
{
    public static void main(String[] args) throws IOException 
    {
        // Create your map, you can assume it will always be <String, String>
        HashMap<String, String> map = new HashMap<String, String>();
        
        // Set up file reading   
        String fileName = "data/numbers.txt";
        FileReader fin = new FileReader(fileName);
        Scanner info = new Scanner(fin);
        // delimiters are # signs, line feeds,carriage returns
        info.useDelimiter("[#\\n\\r]");  
        
        // get information about the first key and value, 
        //which are the meanings of each <key, value> pair
        String keyInfo = info.next();
        String valueInfo = info.next();
        
        String key;
        String value;

        boolean done = !info.hasNext();
        //replace false with the appropriate method call
        while (!done)   // Reads the key/value pairs from the file and puts them into the map   
        {
            key = info.next();  
            value = info.next();
            info.nextLine();
            
            //Add the <key, value> pair to the map
            map.put(key,value);
            done = !info.hasNext();
        }

        info.close();

        Scanner scan = new Scanner(System.in);
        // Interact with user, getting keys and displaying value
        boolean end = false;

        while(!end){
            System.out.println("1. Practice Terms \n2. Take a Practice Quiz \n3. Quit \nChoose a Number: ");
            
            String choice = scan.nextLine();
            if(choice.equals("1")){
                boolean playerDone = false;

                while(!playerDone){
                    System.out.print("\nEnter a key or type menu to exit.");
                    String input = scan.nextLine();

                    if(input.equalsIgnoreCase("menu")){
                        playerDone = true;
                    }
                    else if (map.containsKey(input))
                    {
                        System.out.println("The number is: " + map.get(input));
                    }
                    else
                    {
                        System.out.println("No info available.");
                        
                        System.out.print("Enter the number in words: ");
                        String newValue = scan.nextLine();
                        map.put(input, newValue);
                        FileWriter file = new FileWriter(fileName, true);
                        file.write("\n" + input + "#" + newValue);
                        file.close();
                        System.out.println("New info saved!");
                    }
                }
            }
            else if(choice.equals("2")){
                ArrayList<String> keys = new ArrayList<String>(map.keySet());
                Collections.shuffle(keys);
                int score = 0;
                int total = 0;

                System.out.println("Starting Quiz. Type menu to go back to menu.");
                for(int i = 0; i < keys.size(); i++){
                    String randomKey = keys.get(i);

                    System.out.println("What is the meaning of: " + randomKey);
                    String answer = scan.nextLine();

                    if(answer.trim().equalsIgnoreCase("menu")){
                        break;
                    }
                    total++;
                    if(answer.trim().equalsIgnoreCase(map.get(randomKey).trim())){
                        System.out.println("Correct");
                        score++;
                    }
                    else{
                        System.out.println("Incorrect, the answer is: " + map.get(randomKey));
                    }
                }

                System.out.println("Your score is: " + score + "/" + total);
            }
            else if(choice.equals("3")){
                end = true;
                System.out.println("Thank you for using FlashCards!");
            }
            else
            {
                System.out.println("Invalid choice. Please try again.");
            }
        }
        scan.close();
    }
}