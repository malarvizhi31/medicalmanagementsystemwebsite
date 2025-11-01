package example.medicalmanagement;

import com.mongodb.MongoClient;
import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Service
public class AppointmentService {
    private MongoCollection<Document> appointmentCollection;

    public AppointmentService() {
        try {
            // Connect to MongoDB
            MongoClientURI uri = new MongoClientURI("mongodb://localhost:27017");
            MongoClient mongoClient = new MongoClient(uri);
            MongoDatabase database = mongoClient.getDatabase("medicaldb");

            // Connect to the appointments collection
            appointmentCollection = database.getCollection("appointments");
            System.out.println("✅ Connected to MongoDB 'medicaldb', collection 'appointments'.");
        } catch (Exception e) {
            System.out.println("❌ MongoDB connection failed: " + e.getMessage());
        }
    }

    // Method to add a new appointment
    public boolean addAppointment(String patientId, String doctorName, String appointmentDate, String description) {
        try {
            // Create appointment document
            Document appointment = new Document("patientId", patientId)
                    .append("doctorName", doctorName)
                    .append("appointmentDate", appointmentDate)
                    .append("description", description)
                    .append("createdAt", LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss")));

            // Insert document into MongoDB
            appointmentCollection.insertOne(appointment);
            System.out.println("✅ Appointment successfully added: " + appointment.toJson());
            return true;
        } catch (Exception e) {
            System.out.println("❌ Failed to add appointment: " + e.getMessage());
            return false;
        }
    }
}
