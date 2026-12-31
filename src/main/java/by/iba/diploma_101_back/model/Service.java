package by.iba.diploma_101_back.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import javax.persistence.*;

@EqualsAndHashCode(callSuper = true)
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@DynamicInsert
@DynamicUpdate
@Table(name = "service")
public class Service extends DataObject{
    @Column(name="title")
    private String title;

    @ManyToOne
    @JoinColumn(name = "relatedSpecializationId")
    private Specialization specialization;

    @Column(name="price")
    private String price;

    @Column(name="duration")
    private String duration;

    @Column(name="description")
    private String description;

}
