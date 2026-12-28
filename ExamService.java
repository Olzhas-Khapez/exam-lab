public class ExamService {

    String startExam() { return "Exam started"; }

    boolean isPassed(int percent) {
        return percent >= 60;
    }

    String publishResult() { return "Result published"; }

}