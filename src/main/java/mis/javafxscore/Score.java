
package mis.javafxscore;

public class Score {

    private int chinese;
    private int english;
    private int math;

    // 設定三科成績
    public void setScores(int a, int b, int c) {
        chinese = a;
        english = b;
        math = c;
    }

    // 計算平均成績
    public double getAverage() {
        return (chinese + english + math) / 3.0;
    }

    // 判斷成績等第
    public String getGrade() {
        double average = getAverage();

        if (average >= 90) {
            return "A";
        } else if (average >= 80) {
            return "B";
        } else if (average >= 70) {
            return "C";
        } else if (average >= 60) {
            return "D";
        } else {
            return "F";
        }
    }
}
