package co.egen.somch.lis.entity;


import co.egen.somch.lis.enums.MBMiscIndicator;
import co.egen.somch.lis.enums.MBMiscKey;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;
import org.hibernate.annotations.GenericGenerator;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "lis_microbiology_misc_setup")
@Data
@NoArgsConstructor
@Accessors(chain = true)
public class MicrobiologyMiscSetup extends Auditable {

    @Id
    @GeneratedValue(generator = "uuid")
    @GenericGenerator(name = "uuid", strategy = "uuid2")
    private String id;

    @Enumerated(EnumType.STRING)
    @Column(name = "key")
    private MBMiscKey key;

    @Column(name = "value")
    private String value;

    @Enumerated(EnumType.STRING)
    @Column(name = "indicator")
    private MBMiscIndicator indicator;

}
