package by.iba.diploma_101_back.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@Setter
@Getter
@Entity
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
@Table(name = "doctor")
public class Doctor extends DataObject{

    @Column(name="firstName")
    private String firstName;

    @Column(name="lastName")
    private String lastName;

    @Column(name="education")
    private String education;

    @Column(name="bio")
    private String bio;

    @Column(name="isAvailable")
    private boolean available;

    @Column(name="fee")
    private float fee;

    @Column(name="yearsOfExperience")
    private int yearsOfExperience;

    @Column(name="category")
    private String category;

    @Column(name="profilePhotoLink")
    private String profilePhotoLink;

    @OneToOne
    @JoinColumn(name="specializationId", referencedColumnName="id")
    private Specialization specialization;

}
