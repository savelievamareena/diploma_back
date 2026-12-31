package by.iba.diploma_101_back.model;

import lombok.*;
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
@Table(name = "callrequest")
public class CallRequest extends DataObject{
    @Column(name="name")
    private String name;

    @Column(name = "phoneNumber")
    private String phoneNumber;

    @Column(name = "question")
    private String question;

    @Column(name = "isCalled")
    private boolean isCalled;

    @Column(name="createdAt")
    protected String createdAt;
}
