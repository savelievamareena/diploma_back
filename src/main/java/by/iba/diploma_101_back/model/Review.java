package by.iba.diploma_101_back.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@EqualsAndHashCode(callSuper = true)
@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@DynamicInsert
@DynamicUpdate
@Table(name = "review")
public class Review extends DataObject{

    @ManyToOne
    @JoinColumn(name="doctorId", referencedColumnName="id")
    private Doctor doctor;

    @Column(name="reviewText")
    private String reviewText;

    @Column(name="sender")
    private String sender;

    @Column(name="isShown")
    private boolean shown;

    @Column(name="createdAt")
    protected String createdAt;

}
