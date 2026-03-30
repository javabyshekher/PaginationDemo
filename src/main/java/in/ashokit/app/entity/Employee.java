package in.ashokit.app.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name="emp")
@NoArgsConstructor
@Data
public class Employee {
    @Id
    private Integer empno;
    private String ename;
    private Double sal;
    private String department;
}
