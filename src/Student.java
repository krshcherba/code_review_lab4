/**
 * класс представляет студента с оценками
 */
public class Student {

    private final String studentName;
    private final int[] marks;

    /**
     * создаёт студента с именем и оценками
     *
     * @param studentName имя студента
     * @param marks       массив оценок (будет скопирован)
     */
    public Student(final String studentName, final int[] marks) {
        if (studentName == null || studentName.trim().isEmpty()) {
            throw new IllegalArgumentException("Имя не может быть пустым");
        }

        this.studentName = studentName;
        this.marks = (marks != null) ? marks.clone() : new int[0];
    }

    /**
     * возвращает копию массива оценок
     *
     * @return копия оценок
     */
    public int[] getMarks() {
        return marks.clone();
    }

    /**
     * копирует массив оценок
     *
     * @param original исходный массив
     * @return копия массива или null
     */
    public static int[] copyMarks(final int[] original) {
        return (original != null) ? original.clone() : null;
    }

    /**
     * возвращает текстовое представление студента
     *
     * @return строка вида "Имя: оценка1, оценка2, ..."
     */
    @Override
    public String toString() {
        if (marks.length == 0) {
            return studentName + ": []";
        }

        final StringBuilder result = new StringBuilder(studentName + ": ");

        for (int i = 0; i < marks.length - 1; i++) {
            result.append(marks[i]).append(", ");
        }

        result.append(marks[marks.length - 1]);

        return result.toString();
    }
}