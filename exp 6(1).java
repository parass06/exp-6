import java.io.*;

// The class name is now "Main"
public class Main {
    public static void main(String[] args) {
        Student student = new Student(101, "Alice Smith", "A+");
        String filename = "student.ser"; 

        // --- 1. Serialization ---
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(filename))) {
            out.writeObject(student);
            System.out.println("Student object has been serialized to " + filename);
            System.out.println("Serialized Data: " + student);
        } catch (IOException e) {
            System.err.println("An error occurred during serialization.");
            e.printStackTrace();
        }

        System.out.println("\n------------------------------------\n");
        
        Student deserializedStudent = null;

        // --- 2. Deserialization ---
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(filename))) {
            deserializedStudent = (Student) in.readObject();
            System.out.println("Student object has been deserialized from " + filename);
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("An error occurred during deserialization.");
            e.printStackTrace();
        }
        
        if (deserializedStudent != null) {
            System.out.println("Deserialized Data: \n" + deserializedStudent);
        }
    }
}