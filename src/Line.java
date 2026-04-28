/**
 * класс представляет отрезок линии
 */
public class Line {

    private Point start;
    private Point end;

    /**
     * создаёт линию по двум точкам (с защитным копированием)
     *
     * @param start начальная точка
     * @param end   конечная точка
     */
    public Line(final Point start, final Point end) {
        if (start == null || end == null) {
            throw new IllegalArgumentException(
                "Точки не могут быть null");
        }

        this.start = new Point(start.getX(), start.getY());
        this.end = new Point(end.getX(), end.getY());
    }

    /**
     * создаёт линию по координатам
     *
     * @param x1 координата X начала
     * @param y1 координата Y начала
     * @param x2 координата X конца
     * @param y2 координата Y конца
     */
    public Line(final int x1, final int y1, final int x2, final int y2) {
        this(new Point(x1, y1), new Point(x2, y2));
    }

    /**
     * возвращает начальную точку (копию)
     *
     * @return копия начальной точки
     */
    public Point getStart() {
        return new Point(start.getX(), start.getY());
    }

    /**
     * возвращает конечную точку (копию)
     *
     * @return копия конечной точки
     */
    public Point getEnd() {
        return new Point(end.getX(), end.getY());
    }

    /**
     * изменяет начальную точку
     *
     * @param start новая начальная точка
     */
    public void setStart(final Point start) {
        if (start == null) {
            throw new IllegalArgumentException("Точка не может быть null");
        }

        this.start = new Point(start.getX(), start.getY());
    }

    /**
     * изменяет конечную точку
     *
     * @param end новая конечная точка
     */
    public void setEnd(final Point end) {
        if (end == null) {
            throw new IllegalArgumentException("Точка не может быть null");
        }

        this.end = new Point(end.getX(), end.getY());
    }

    /**
     * возвращает длину линии (округлённую до целого)
     *
     * @return длина линии
     */
    public int getLength() {
        final int dx = end.getX() - start.getX();
        final int dy = end.getY() - start.getY();
        final double length = Math.sqrt(dx * dx + dy * dy);

        return (int) Math.round(length);
    }

    /**
     * возвращает текстовое представление линии
     *
     * @return строка с описанием линии
     */
    @Override
    public String toString() {
        return "Линия от " + start + " до " + end;
    }
}