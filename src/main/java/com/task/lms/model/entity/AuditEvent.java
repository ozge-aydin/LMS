package com.task.lms.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import javax.xml.bind.annotation.XmlRootElement;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "audit_event")
@XmlRootElement
@Data
@EqualsAndHashCode
@ToString
@AllArgsConstructor
@NoArgsConstructor
public class AuditEvent implements Serializable {

    @Id
    @GeneratedValue
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "event_type", nullable = false, length = 255)
    private String eventType;

    @Column(name = "event_date", insertable = false, updatable = false)
    @Temporal(TemporalType.TIMESTAMP)
    private Date eventDate;

    @Size(max = 50)
    @Column(name = "entity_name", length = 50)
    private String entityName;

    @Column(name = "entity_id")
    private String entityId;

    @JoinColumn(name = "event_author", referencedColumnName = "id", nullable = false)
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private Users eventAuthor;

    @Size(max = 4000)
    @Column(length = 4000)
    private String description;

    public Date getEventDate() {
        return eventDate == null ? null : new Date(eventDate.getTime());
    }

    public void setEventDate(Date eventDate) {
        this.eventDate = (eventDate == null ? null : new Date(eventDate.getTime()));
    }
}
