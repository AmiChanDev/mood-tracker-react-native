package hibernate;

import java.io.Serializable;
import javax.persistence.*;

@Entity
@Table(name = "mood")
public class Mood implements Serializable {

    @Id
    @Column(name = "id")
    private long id;

    @Column(name = "mood")
    private String mood;

    @Column(name = "note")
    private String note;

    @Column(name = "image")
    private String image;

    @Column(name = "date")
    private String dateString;

    public Mood() {
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getMood() {
        return mood;
    }

    public void setMood(String mood) {
        this.mood = mood;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }

    public String getImage() {
        return image;
    }

    public void setImage(String image) {
        this.image = image;
    }

    public String getDateString() {
        return dateString;
    }

    public void setDateString(String dateString) {
        this.dateString = dateString;
    }
}
