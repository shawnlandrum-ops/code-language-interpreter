import java.nio.file.Paths;
import java.util.LinkedList;
import java.util.Scanner;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class workspace implements mainMenu{
    LinkedList<String> list = new LinkedList<>();
    Scanner input = new Scanner(System.in);
    
    public void mainMenu(){
        System.out.println("Main Menu\n");
        System.out.println("0) Exit");
        System.out.println("1) Workspace");
        System.out.println("2) See C++ code format");
        String menuChoice = input.nextLine();
        menuSelection(menuChoice);
    }
    
    public void menuSelection(String menuChoice){
        if (menuChoice.equals("0")){
            System.out.println("Exiting program...");
        } else if (menuChoice.equals("1")){
            System.out.println("Workspace\n");
            codeOptions();
        } else if (menuChoice.equals("2")){
            System.out.println("C++ code format\n");
            System.out.println("FORMAT:");
            System.out.println("Class - int main(){");
            System.out.println("    Method - public void(or return datatype) [methodName]{ *OPTIONAL*");
            System.out.println("        Function - for (int i=0;i<[int choice];i++){ *OPTIONAL*");
            System.out.println("            Variables - [datatype] [variableName] = [value]");
            System.out.println("            Operations - variableName(numeric) [+,-,*,or/] variableName(numeric) or number");
            System.out.println("            Print statements - std::cout << 'printStatement'(in parenthesis) << std::endl");
            System.out.println("        }");
            System.out.println("    }");
            System.out.println("}");
            start();
        }
        
    }
    
    public void codeOptions(){
                               
        System.out.println("\nOptions");
        System.out.println("0) exit workspace");
        System.out.println("1) variable");
        System.out.println("2) print");
        System.out.println("3) operation");
        System.out.println("4) start function");
        System.out.println("5) end function");
        System.out.println("6) see completed code");
        System.out.println("Choice:");
        String choice = input.nextLine();
        inputCode(choice);
    }
    
    public void inputCode(String codeChoice){
        if (codeChoice.equals("0")){
            start();
        } else if (codeChoice.equals("1")){
            System.out.println("variable\n");
            System.out.println("choose data type:");
            System.out.println("0) Exit, 1) integer, 2) string, 3) boolean, 4) float");
            String dataType = input.nextLine();
            if (!dataType.equals("0")){
                if (dataType.equals("1")){
                    try{
                        String dt = "int";
                        System.out.println("choose name for variable");
                        String name =input.nextLine() ;
                        System.out.println("choose value");
                        int value = Integer.parseInt(input.nextLine());
                        System.out.println("Writing...");
                        writeInt(dt, name, value);
                    }  catch (Exception e){
                        System.out.println("Invalid input");
                        codeOptions();
                    }
                } else if (dataType.equals("2")){
                    try{
                        String dt = "std::string";
                        System.out.println("choose name for variable");
                        String name =input.nextLine() ;
                        System.out.println("choose value");
                        String value = input.nextLine();
                        System.out.println("Writing...");
                        writeString(dt, name, value);
                    }  catch (Exception e){
                        System.out.println("Invalid input");
                        codeOptions();
                    }
                } else if (dataType.equals("3")){
                    try{
                        String dt = "bool";
                        System.out.println("choose name for variable");
                        String name =input.nextLine() ;
                        System.out.println("1) True or  2) False");
                        int value = Integer.parseInt(input.nextLine());
                        System.out.println("Writing...");
                        writeBool(dt, name, value);
                    }  catch (Exception e){
                        System.out.println("Invalid input");
                        codeOptions();
                    }
                } else if (dataType.equals("4")){
                    try{
                        String dt = "float";
                        System.out.println("choose name for variable");
                        String name =input.nextLine() ;
                        System.out.println("choose value");
                        float value = Float.parseFloat(input.nextLine());
                        System.out.println("Writing...");
                        writeFloat(dt, name, value);
                    }  catch (Exception e){
                        System.out.println("Invalid input");
                        codeOptions();
                    }
                }
                
                
            } else {
                codeOptions();
            }
        } else if (codeChoice.equals("2")){
            System.out.println("print\n");
            System.out.println("enter what you want to print (use parenthesis):");
            String printStatement = input.nextLine();
            System.out.println("writing...");
            writePrint(printStatement);
            
        }
        else if (codeChoice.equals("3")){
            try {
                //String operator;
                System.out.println("operation\n");
                System.out.println("enter value 1 (existing variable name)");
                String val1 = input.nextLine();
                System.out.println("choose operator 1)+ 2)- 3)* 4)/");
                int choice = Integer.parseInt(input.nextLine());
                
                System.out.println("enter value 2 (existing variable name or number)");
                String val2 = input.nextLine();
                System.out.println("writing...");
                writeOperation(choice, val1, val2);
            } catch (Exception e) {
                System.out.println("Invalid input");
                codeOptions();
            }
        }
        else if (codeChoice.equals("4")){
            System.out.println("function\n");
            System.out.println("enter starting number");
            int startNum = Integer.parseInt(input.nextLine());
            System.out.println("enter ending number");
            int endNum = Integer.parseInt(input.nextLine());
            System.out.println("writing...");
            writeFunction(startNum, endNum);
        }
        else if (codeChoice.equals("5")){
            System.out.println("ending function\n");
            list.add("}");
        }
        else if (codeChoice.equals("6")){
            printWrittenCode();
        }
        
    }
    
    public void writeInt(String datatype, String name, int value){
        String cppCode = datatype +" "+ name + " = " + value+";";
        System.out.println(cppCode);
        list.add(cppCode);
        codeOptions();
        
        
    }
    public void writeString(String datatype, String name, String value){
        String cppCode = datatype +" "+ name + " = " + value+";";
        System.out.println(cppCode);
        list.add(cppCode);
        codeOptions();


    }
    public void writeFloat(String datatype, String name, float value){
        String cppCode = datatype +" "+ name + " = " + value+";";
        System.out.println(cppCode);
        list.add(cppCode);
        codeOptions();


    }
    public void writeBool(String datatype, String name, int value){
        if (value == 1){
            String cppCode = datatype +" "+ name + " = " + "True;";
            System.out.println(cppCode);
            list.add(cppCode);
        } else if (value == 2){
            String cppCode = datatype +" "+ name + " = " + "False;";
            System.out.println(cppCode);
            list.add(cppCode);
            codeOptions();
        }
        


    }
    public void writePrint(String printStatement){
        String cppCode = "std::cout << " +printStatement + " << std::endl;";
        System.out.println(cppCode);
        list.add(cppCode);
        codeOptions();
    }
    public void writeOperation(int op, String value, String value2){
        String operator = "";
        if (op == 1) {
            operator = "+";
        } else if (op == 2) {
            operator = "-";
        } else if (op == 3) {
            operator = "*";
        } else if (op == 4) {
            operator = "/";
        }
        String cppCode = value + operator + value2+";";
        System.out.println(cppCode);
        list.add(cppCode);
        codeOptions();
        
    }
    public void writeFunction(int start, int end){
        String cppCode = "for (int i = "+start+"; i < " + end + " i++){ ";
        System.out.println(cppCode);
        list.add(cppCode);
        codeOptions();
    }
    
    
    public void printWrittenCode(){
        //return list;
        for (String cppCode : list) {
            System.out.println(cppCode);
        }
        System.out.println("write to blank file? Y/N");
        String choice = input.nextLine();
        if (choice.equals("Y")){
            list.addFirst("int main(){");
            list.addLast("}");
            Path file = Path.of("blankFile");
            try{
                System.out.println("Writing to file...");
                for (String cppCode : list) {
                    Files.writeString(file, cppCode);
                }
                for (String cppCode : list) {
                        System.out.println("YOUR COMPLETE CODE:\n");
                    System.out.println(cppCode);
                }
            } catch (Exception e) {
                System.out.println("Couldn't write to blank file");
            }
        }
        codeOptions();
        
    }
    
    public void start(){
        mainMenu();
    }
    
    public static void main(String[] args) {
        workspace w = new workspace();       
        w.start();
    }
}
