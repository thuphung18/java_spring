package Entity;

import com.mysql.cj.exceptions.StreamingNotifiable;
import jakarta.persistence.*;

import java.util.Date;

@Entity

public class Person {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;
    private String fullName;
    private Date dateOfBirth;
    @OneToOne(mappedBy = "user",cascade = CascadeType.ALL)
    private Profile profile;

    public Person() {
    }

    public Person(String name, String fullName, Date dateOfBirth, Profile profile) {

        this.name = name;
        this.fullName = fullName;
        this.dateOfBirth = dateOfBirth;
        this.profile = profile;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public Date getDateOfBirth() {
        return dateOfBirth;
    }

    public void setDateOfBirth(Date dateOfBirth) {
        this.dateOfBirth = dateOfBirth;
    }

    public Profile getProfile() {
        return profile;
    }

    public void setProfile(Profile profile) {
        this.profile = profile;
    }
}
