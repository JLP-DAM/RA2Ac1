package accesdades.ra2.ac1.accesdades_ra2_ac1;

// Classe per representar les dades d'un estudiant
// Té setters i getters per cada propietat
public class Student {
    public long id;
    public String name;
    public String surname;

    public int age;

    public String course;
    public int year;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }


    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }


    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }


    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }


    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }


    public int getYear() {
        return year;
    }
    
    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "Student[id=" + id + ", name=" + name + ", surname=" + surname + ", course=" + course + ", year=" + year
                + "]";
    }
}