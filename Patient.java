/**
 * @author Myanh Nguyen
 * CIS 36B
 */

public class Patient {
    
    /**Variable Declarations*/
    
    private int id;
    private String firstName;
    private String lastName;
    private String assignedHygienist;
    private String nextAppointment;
    private String[][] dentalChart;
    
    /**Constructors*/
    
    /**
     * Assigns values to id, firstName and lastName
     * Assigns default values of 
     * "No hygienist assigned" to assignedHygienist
     * and "No appointment scheduled" to nextAppointment
     * Calls initializeDentalChart() method
     * @param theId the patient id
     * @param fName the patient first name
     * @param lName the patient last name
     */
    public Patient(int theId, String fName, String lName) {
      id = theId;
      firstName = fName;
      lastName = lName;
      assignedHygienist = "No hygienist assigned";
      nextAppointment = "No appointment scheduled";
      initializeDentalChart();
     
    }
    
    /**
     * Assigns values to id, firstName, lastName,
     * assignedHygienist, and nextAppointment
     * Calls initializeDentalChart() method
     * @param theID the patient id
     * @param fName the patient first name
     * @param lName the patient last name
     * @param hygienist the hygienist assigned to the patient
     * @param appointment the next appointment
     */
    public Patient(int theID, String fName, String lName, String hygienist, String appointment) {
      id = theID;
      firstName = fName;
      lastName = lName;
      assignedHygienist = hygienist;
      nextAppointment = appointment;
      initializeDentalChart();
        
    }
    
    /**Accessors*/
    
    /**
     * Returns the Patient id
     * @return the patient id
     */
   public int getId(){
      return id;
   }

    /**
     * Returns the patient first name
     * @return the first name
     */
   public String getFirstName(){
      return firstName;
   }

    /**
     * Returns the patient last name
     * @return the last name
     */
   public String getLastName(){
      return lastName;
   }

    /**
     * Returns the patient's assigned hygienist
     * @return the hygienist
     */
   public String getAssignedHygienist(){
      return assignedHygienist;
   }

    /**
     * Returns the date of the patient's
     * next appointment
     * @return the next appointment
     */
   public String getNextAppointment(){
      return nextAppointment;
   }

    /**
     * Returns the patient's teeth chart
     * @return the dental chart
     */
   public String[][] getDentalChart(){
      return dentalChart;
   }
    
    /**Mutators*/
    
    /**
     * Assigns a new id to the patient
     * @param newid the new id
     */
   public void setId(int newid){
      id = newid;
   }
    
    /**
     * Assigns a new first name to the patient
     * @param newFirst the updated last name
     */
   public void setFirstName(String newFirst){
      firstName = newFirst;
   }
     
    /**
     * Assigns a new last name to the patient
     * @param newLast the updated last name
     */
   public void setLastName(String newLast){
      lastName = newLast;
   }
    
    /**
     * Assigns a new hygienist to the patient
     * @param assignedHygienist the updated hygienist
     */
   public void setAssignedHygienist (String newHy){
      assignedHygienist = newHy;
   }
    
    /**
     * Updates the patient's next appointment
     * @param nextAppointment the new appointment
     */
   public void setNextAppointment(String newDate){
      nextAppointment = newDate;
   }
    
    /**
     * Updates a specific tooth in the dental chart
     * to be a crown (represented as a "C")
     * @param row the row where the tooth is located
     * @param col the column where the tooth is located
     */
    public void updateCrown(int row, int col) {
        dentalChart[row][col] ="C";
    }
    
    /**
     * Updates a specific tooth in the dental chart
     * to be a filling (represented as an "F")
     * @param row the row where the tooth is located
     * @param col the column where the tooth is located
     */
    public void updateFilling(int row, int col) {
      dentalChart[row][col] ="F";  
    }
    
    /**
     * Updates a specific tooth in the dental chart
     * to be a filling (represented as an "X")
     * @param row the row where the tooth is located
     * @param col the column where the tooth is located
     */
    public void updateCavity(int row, int col) {
      dentalChart[row][col] ="X";    
    }
    
    
    /**Additional Methods*/
    
    /**
     * Returns a String containing the patient id, first name, 
     * last name, hygienist and next appointment 
     * @return a String in the format:
     * Patient ID: <id>
     * Patient Name: <firstName> <lastName>
     * Hygienist: <assignedHygienist>
     * Upcoming appointment: <nextAppointment>
     * Note that there are no <> around the information.
     * The <> mean fill in the blank
     */
    @Override public String toString() {
       return "Patient ID: " + id + "\nPatient Name: " + firstName + " " + lastName
         + "\nHygienist: " + assignedHygienist + "\nUpcoming appointment: "
         + nextAppointment;
    }
    
    /**
     * Creates a String of the dental chart, including the
     * name of the patient for printing to the console
     * @return a String in the format: 
     * \n + firstName + " " + lastName + ":\n"
     * Column numbers, aligned to chart
     * Followed by patient teeth with row numbers (1-7)
     */
    public String dentalChartToString() {
      String dentalStr = "";
      dentalStr += "\n" + firstName + " " + lastName + ":\n";
      dentalStr += "  12345678\n";
      
      for(int i = 0; i < dentalChart.length; i++) {
         dentalStr += (i + 1) + " ";
         for(int j = 0; j < dentalChart[i].length; j++) {
            dentalStr += dentalChart[i][j];
         }
         dentalStr += "\n";
      }
      
      return dentalStr;
    }
    
    /**
     * Initializes the dental chart, including the
     * name of the patient. 
     * This method only called by the constructor
     */
    private void initializeDentalChart() {
        final int SIZE = 8; //avoiding magic numbers
        final int SUBTRACTOR = 2;
        dentalChart = new String[SIZE-1][SIZE];
       
        for(int i = 0; i < dentalChart.length; i++) {
            for(int j = 0; j < dentalChart[i].length; j++) {
                if(i == 0 && (j >= SUBTRACTOR && j < SIZE - SUBTRACTOR)) { //front teeth
                    dentalChart[i][j] = "O";
                } else if ((i == 1 && j == 1) || (i == 1 && j == SIZE - SUBTRACTOR)) { //side teeth
                    dentalChart[i][j] = "O";
                } else if ((j == 0 || j == SIZE - 1) && (SUBTRACTOR <= i && i <= SIZE - SUBTRACTOR)) { //back teeth
                    dentalChart[i][j] = "O";
                } else if ((j == SIZE - 1) && (SUBTRACTOR <= i && i <= SIZE - SUBTRACTOR)) {
                    dentalChart[i][j] = "O"; 
                } else {
                    dentalChart[i][j] = " ";
                }
            }
            
        }
        
    }
    

}
