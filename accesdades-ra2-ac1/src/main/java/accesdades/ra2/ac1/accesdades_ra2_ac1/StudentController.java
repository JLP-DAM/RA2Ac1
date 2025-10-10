package accesdades.ra2.ac1.accesdades_ra2_ac1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@RestController
@RequestMapping("/api")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    // Obtenim la llista d'estudiants i la donem a la funció, que mostrará un json amb un array d'estudiants
    @GetMapping("/students")
    public List<Student> getStudents() {
        List<Student> students = studentRepository.findAll();

        return students;
    }
    
    // Cridem al repositori per que generi 10 usuaris
    @PostMapping("/students/batch")
    public String addStudents() {
        studentRepository.insertData();

        return "Success: Students posted";
    }
    
}