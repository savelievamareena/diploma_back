package by.iba.diploma_101_back.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
@Table(name = "report")
public class Report extends DataObject{
    @Column(name = "text")
    private String text;

    @OneToOne
    @JoinColumn(name = "appointmentId", referencedColumnName = "id")
    @JsonIgnore
    private Appointment appointment;

}
