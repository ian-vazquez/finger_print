import java.util.Scanner;
import java.io.IOException;
import java.io.File;

public class ThreatDetection {
    
    public static void main(String[] args) throws IOException {
        Scanner input = new Scanner(System.in);
        
        double epsilon = 90.0; 
        double accuracy = 0.0;
        FingerPrint original = loadFingerprint("original.txt");



        // TODO 2: Ask the user for the Max Tries and save it to a variable
        System.out.print("Insert the amount of max tries: ");
        
        int maxTries = input.nextInt();
        int tries = 0;

        while(tries < maxTries) {
            System.out.print("Put the file name you would like to use: ");
            try {
            String url = input.next();
            FingerPrint compareFile = loadFingerprint(url);
            accuracy = computeAccuracy(original, compareFile);
            }
            catch (IOException e) {
                System.out.println("File not found. Please try again.");
                continue; 
            }
            if (accuracy >= epsilon) {
                System.out.println(" Accuracy: " + accuracy + "% Access Granted");
                return;
            } else {
                tries++; 
                System.out.println(" Accuracy: " + accuracy + "% Access Denied. You have " + (maxTries - tries) + " tries left.");
            }
        }
        System.out.println("Max tries reached. Access Denied.");
        
    }
    
    // TODO 6: Implement computeAccuracy
    public static double computeAccuracy(FingerPrint original, FingerPrint user) {
        double matched = 0;
        
        for(int i =0; i < original.getData().length; ++i) {
            for (int j = 0; j < original.getData()[i].length; ++j) {
                if(original.getData()[i][j].equals(user.getData()[i][j])) {
                    matched++;
                }
            }
        }
        return (((double) matched / (double) original.getNumberOfPixels()) * 100.00);
    }

    // Helper method to load a fingerprint file
    public static FingerPrint loadFingerprint(String filename) throws IOException {
        return new FingerPrint(filename);
    }          
}
