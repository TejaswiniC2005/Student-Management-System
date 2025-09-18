package backend;

import dao.StudentDAO;
import models.Student;
import com.google.gson.Gson;
import static spark.Spark.*;



public class Main {
    public static void main(String[] args) {
        StudentDAO dao = new StudentDAO();
        Gson gson = new Gson();

        port(4567);

        // Serve frontend static files
        staticFiles.location("/frontend");

        // Add student
        post("/addStudent", (req, res) -> {
            Student student = gson.fromJson(req.body(), Student.class);
            dao.addStudent(student);
            res.type("application/json");
            return gson.toJson(student);
        });

        // List all students
        get("/listStudents", (req, res) -> {
            res.type("application/json");
            return gson.toJson(dao.getAllStudents());
        });
    }
}
