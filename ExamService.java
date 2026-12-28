public class ExamService {

    String startExam() { return "Exam started"; }

    boolean isPassed(int percent) {
        return percent >= ExamConfig.PASS_PERCENT;
    }

    String publishResult() { return "Result published"; }

}