public class ExamService {

    String startExam() { return "Exam started"; }

    boolean isPassed(int percent) {
        return percent >= 40;
    }

    String publishResult() { return "Result published"; }

}