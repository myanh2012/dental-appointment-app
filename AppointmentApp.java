/**
 * @author Myanh Nguyen
 * CIS 36B
 */

import java.util.Scanner;
import java.util.ArrayList;
import java.io.*;

public class AppointmentApp {
   public static void main(String[] args) throws IOException {
      String[] hygienists = {"Dan Felipe", "Jasmine Brown", "Jin Yong"};

      ArrayList<Patient> patients = new ArrayList<Patient>();
      Patient patient = null;
      String firstName, lastName, choice;
      int id;
      final String FILE_NAME = "patient_records.txt";
      File file = new File(FILE_NAME);
      
      readFile(patients, hygienists, file); // read file   
        
      Scanner scnr = new Scanner(System.in);
      boolean repeat = true;
      System.out.println("Welcome to the Dental Appointment and Record App!\n");
      
      while(repeat) {
         System.out.println("Please select from one of the following options:\n");
         System.out.println("1. Search for patient by id.");
         System.out.println("2. Search for patient by first and last name.");
         System.out.print("\nEnter the number of your choice: ");
         choice = scnr.next();
         
         if (choice.equals("1")) {
            System.out.print("Enter the patient id: ");
            id = scnr.nextInt();
            int index = binarySearchById(patients, id);
               if (index >= 0){
                  patient = patients.get(index);
                  repeat = false;
               }
               else {
                  System.out.println("This patient is not on file.\nPlease create a new account.");
                  System.out.print("Enter the patient first name: ");
                  firstName = scnr.next();
                  System.out.print("Enter the patient last name: ");
                  lastName = scnr.next();
                  boolean nameKnown = true;
                  patient = createAccount(patients, nameKnown, firstName, lastName, scnr);
               }
            repeat = false; 

         } else if(choice.equals("2")) {
            System.out.println("Enter the patient information below:");
            System.out.println("First Name: ");
            firstName = scnr.next();
            System.out.println("Last Name: ");
            lastName = scnr.next();
            int index = binarySearchByName(patients, firstName, lastName);
            if (index >= 0){
                  patient  = patients.get(index);
                  repeat = false;
            }
            else {
               System.out.println("This patient is not on file.");
               System.out.println("Creating a new account for " + firstName + " " + lastName + "...");
               patient = createAccount(patients, true, firstName, lastName, scnr);
            }
            
            repeat = false;
         } else {
            System.out.println("Invalid option. Please try again\n");
         }
      }
      System.out.println("\nHere is the information we have on file: ");
      System.out.println(patient);


      repeat = true;
      while(repeat) {
         System.out.println("\nPlease select from one of the following options:\n");
         System.out.println("A. Assign new hygenist");
         System.out.println("S. Schedule a patient appointment");
         System.out.println("V. View and update patient dental chart");
         System.out.println("Q. Quit");
         System.out.print("\nEnter your choice: ");
         choice = scnr.next();
         if(choice.equalsIgnoreCase("A")) {
            System.out.println("Please select from one of the following hygienists:");
            for (int i = 0; i < hygienists.length; i++){
               System.out.println(i + ". " + hygienists[i]);
            }
            System.out.println("Enter the number of your choice:");
            int num = scnr.nextInt();
            patient.setAssignedHygienist(hygienists[num]);
            System.out.println("Here is the updated patient information:");
            System.out.println(patient);
         }   

         else if (choice.equalsIgnoreCase("S")) {
            System.out.print("Currently scheduled appointment:");
            System.out.println(patient.getNextAppointment());
            System.out.println("Reschedule this appointment?");
            System.out.println("Enter 1 for yes or any other key + enter to return to main menu: ");
            
            String num2 = scnr.next();
            if (num2.equals("1")){   
               System.out.println("Enter the new appointment date: ");
               scnr.nextLine();
               String newDate = scnr.nextLine();
               patient.setNextAppointment(newDate);
               System.out.println( patient.getFirstName() + " " + patient.getLastName() +
               "'s next appointment is now scheduled for  ");
               System.out.println(patient.getNextAppointment());
            }

         }
            
         else if(choice.equalsIgnoreCase("V")) {
            String dentalStr = patient.dentalChartToString();
            System.out.println(dentalStr);
            System.out.println("Update this chart?");
            System.out.println("Enter 1 for yes or any other key + enter to return to main menu");
            System.out.println("Enter your choice: ");
            String num2 = scnr.next();
            if (num2.equals("1")){
               boolean looping = true;
               while (looping) {   
                  System.out.println("Please select from one of the following options: ");
                  System.out.println("1. Cavity\n2. Filling\n3. Crown");
                  System.out.println("Enter your choice or 0 to return to main menu:");
                  String teeth = scnr.next();
                  
                  if (teeth.equals("1")){
                     System.out.println("Next, enter the row of the tooth to update: ");
                     int row = scnr.nextInt();
                     System.out.println("Enter the column of the tooth to update: ");
                     int col = scnr.nextInt();
                     patient.updateCavity(row - 1, col - 1);
                     System.out.println("Updating Record...");
                     dentalStr = patient.dentalChartToString();
                     System.out.println(dentalStr);
                     
                  }
                  else if (teeth.equals("2")){
                     System.out.println("Next, enter the row of the tooth to update: ");
                     int row = scnr.nextInt();
                     System.out.println("Enter the column of the tooth to update: ");
                     int col = scnr.nextInt();
                     patient.updateFilling(row - 1, col - 1);
                     System.out.println("Updating Record...");
                     dentalStr = patient.dentalChartToString();
                     System.out.println(dentalStr);
                     
                  }
                  else if (teeth.equals("3")){
                     System.out.println("Next, enter the row of the tooth to update: ");
                     int row = scnr.nextInt();
                     System.out.println("Enter the column of the tooth to update: ");
                     int col = scnr.nextInt();
                     patient.updateCrown(row - 1, col - 1);
                     System.out.println("Updating Record...");
                     dentalStr = patient.dentalChartToString();
                     System.out.println(dentalStr);
                  }
                  else if (teeth.equals("0")){
                     System.out.println("Returning to main menu");
                     looping = false;
                  }
                 
                  
                  }
            }
            
                
         } else if (choice.equalsIgnoreCase("Q")) {
            repeat = false;

         } else {
            System.out.println("Invalid menu option. Enter A, S, V, or Q only");
         }

      }
        //fill in missing line here to close Scanner
        System.out.println("\nGoodbye!");
    }

    /**
     * Reads data from the given file and populates the ArrayList of Patients
     * @param patients the ArrayList of Patients
     * @param hygienists the array of hygienist options
     * @param file a File object connected to a String file name
     * @throws IOException when file cannot be found
     */
   public static void readFile(ArrayList<Patient> patients, String[] hygienists, File file) throws IOException {
      Scanner scnr = new Scanner(file);
      while (scnr.hasNext()){
         int id = scnr.nextInt();
         String first = scnr.next();
         String last = scnr.next();
         scnr.nextLine();
         String app = scnr.nextLine();
         int hyIdx = scnr.nextInt();
         String hygienist = hygienists[hyIdx];
         Patient patient = new Patient(id, first, last,  hygienist, app);
         patients.add(patient);
      }
      scnr.close();
   }

    /**
     * Sorts the given ArrayList of patients in ascending
     * numerical order by id
     * @param patients the ArrayList of Patients
     * Hint: You will need to call get and set methods
     * from the ArrayList class to write this method!
     */
   public static void bubbleSortById(ArrayList<Patient> patients) {
      for (int i = 0; i < patients.size(); i++){
         for (int j = 0; j < patients.size() - i - 1; j++){
            if ( patients.get(j).getId() > patients.get(j + 1).getId()){
               Patient temp = patients.get(j);
               patients.set(j, patients.get(j + 1));
               patients.set(j + 1, temp);
            }
         }
      }

   }

    /**
     * Sorts the given ArrayList of patients in ascending
     * order by last name and then by first name
     * @param patients the ArrayList of Patients
     * Hint: What happens if the last names are the same
     * but the first names are different?
     */
   public static void bubbleSortByName(ArrayList<Patient> patients) {
      for (int i = 0; i < patients.size(); i++){
         for (int j = 0; j < patients.size() - i - 1; j++){
            if (patients.get(j).getLastName().compareTo(patients.get(j + 1).getLastName()) > 0){
               Patient temp = patients.get(j);
               patients.set(j, patients.get(j + 1));
               patients.set(j + 1, temp);
            }
            
            else if (patients.get(j).getLastName().equals(patients.get(j + 1).getLastName())){
               if (patients.get(j).getFirstName().compareTo(patients.get(j + 1).getFirstName()) > 0){
                  Patient temp = patients.get(j);
                  patients.set(j, patients.get(j + 1));
                  patients.set(j + 1, temp);
               }
            }
            
         }
      }
   }

    /**
     * Searches for a Patient with a matching id within the patients ArrayList
     * @param patients the ArrayList of patients
     * @param id the id to search for
     * @return the location in the patients ArrayList where the matching
     * Patient with the given id is stored or -1 if not found
     */
   public static int binarySearchById(ArrayList<Patient> patients, int id) {
      int low = 0;
      int high = patients.size() - 1;
      int mid;
      
      bubbleSortById(patients);
      while (low <= high){
         mid = (high + low) / 2; 
         if (patients.get(mid).getId() == id){
            return mid;
         }
         else if (id < patients.get(mid).getId()){
            high = mid - 1;
         }
         else {
            low = mid + 1;
         }
      }
      return -1;
   }

    /**
     * Searches for a Patient with a matching first and last name
     *  within the patients ArrayList
     * @param patients the ArrayList of patients
     * @param first the patient first name to search for
     * @param last the patient last name to search for
     * @return the location in the patients ArrayList where the matching
     * Patient with the given first and last is stored or -1 if not found
     */
    public static int binarySearchByName(ArrayList<Patient> patients, String first, String last) {
      int low = 0;
      int high = patients.size() - 1;
      int mid;
      
      bubbleSortByName(patients);
      while (low <= high){
         mid = (high + low) / 2; 
         if (patients.get(mid).getLastName().equals(last)){
            if (patients.get(mid).getFirstName().equals(first)){
               return mid;
            }
            else if (first.compareTo( patients.get(mid).getFirstName() ) < 0){
               high = mid - 1;
            }
            else {
               low = mid + 1;
            }
         }
         else if (last.compareTo( patients.get(mid).getLastName()) < 0){
            high = mid - 1;
         }
         else {
            low = mid + 1;
         }
      }
       return -1;
    }

    /**
     * Prompts for new patient information and then
     * Creates a new Patient and insert it into ArrayList
     * The patient should be assigned a first and last name
     * and the dentalChart should be initialized
     * The assignedHygienist and nextAppointments
     * for this patient are to be assigned default values of
     * "No hygienist assigned"
     * and "No appointment scheduled"
     * The id should be the next available ArrayList index + 1000
     * @param patients the ArrayList of patients
     * @param nameKnown whether the Patient name is known
     * @param first the patient first name, if known, an empty
     * String otherwise
     * @param last the patient first name, if known, an empty
     * String otherwise
     * @param input a Scanner connected to System.in
     * @return the patient that was created
     */
    public static Patient createAccount(ArrayList<Patient> patients, boolean nameKnown,
            String first, String last, Scanner input) {
        if(!nameKnown) {
            System.out.print("Enter the patient first name: ");
            first = input.next();
            System.out.print("Enter the patient last name: ");
            last = input.next();
        }
        final int IDVAL = 1000;
        int newId =  patients.size() + IDVAL;
        Patient patient = new Patient(newId, first, last);
        patients.add(patient);
        return patient;
    }
}
