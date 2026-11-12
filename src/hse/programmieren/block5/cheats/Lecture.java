package hse.programmieren.block5.cheats;

public class Lecture {

    private final Long lectureId;
    private final String lectureName;

    public Lecture(Long lectureId, String lectureName) {
        this.lectureId = lectureId;
        this.lectureName = lectureName;
    }

    public Long getLectureId() {
        return lectureId;
    }

    public String getLectureName() {
        return lectureName;
    }
}
