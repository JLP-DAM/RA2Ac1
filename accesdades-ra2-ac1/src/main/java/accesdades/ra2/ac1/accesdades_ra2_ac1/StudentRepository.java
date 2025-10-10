package accesdades.ra2.ac1.accesdades_ra2_ac1;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentRepository {
    
    @Autowired
    private JdbcTemplate jdbcTemplate;

    // Objecte que utilitzem per representar el resultSet que ens retorna un query per poder interpretar les columnes
    private static final class StudentRowMapper implements RowMapper<Student> {
        @Override
        public Student mapRow(ResultSet resultSet, int rowNumber) throws SQLException {
            Student student = new Student();
            student.setId(resultSet.getLong("id"));
            student.setName(resultSet.getString("nom"));
            student.setSurname(resultSet.getString("cognom"));
            student.setYear(resultSet.getInt("age"));
            student.setCourse(resultSet.getString("course"));
            student.setYear(resultSet.getInt("anyo"));

            return student;
        }
    }

    // Crea 10 nous estudiants i els inserta
    public void insertData() {
        for (int index = 1; index <= 10; index++) {
            jdbcTemplate.update("insert into students (nom, cognom, age, course, anyo) values (?, ?, ?, ?, ?)", "Nom" + index, "Cognom" + index, index * 5, "Cicle" + index, index);
        }
    }

    // Retorna una llista de tots els estudiants
    public List<Student> findAll() {
        return jdbcTemplate.query("select id, nom, cognom, age, course, anyo from students", new StudentRowMapper());
    }
}