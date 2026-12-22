package serializationtest;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class Serializer {
    
    public static void serialize()
    {
    	Employee e = new Employee();
        e.name = "Reyan Ali";
        e.address = "Phokka Kuan, Ambehta Peer";
        e.SSN = 11122333;
        e.number = 101;
        
        try
        {
        	FileOutputStream fileOut = new FileOutputStream("C:\\Users\\AmirHossein\\Desktop\\employee.ser");
        	ObjectOutputStream out = new ObjectOutputStream(fileOut);
        	out.writeObject(e);
        	out.close();
        	fileOut.close();
        	System.out.printf("Serialized data is saved in /tmp/employee.ser");
        }
        catch(IOException ex)
        {
        	ex.printStackTrace();
        }
    }
	
}
