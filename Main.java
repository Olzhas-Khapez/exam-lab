public class Main {
    public static void main(String[] args) {
        ExamService service = new ExamService();

        System.out.println(service.startExam());
        System.out.println("49% - " + service.isPassed(49));
        System.out.println("50% - " + service.isPassed(50));
        System.out.println(service.publishResult());

        for (ExamStatus status : ExamStatus.values()) {
            System.out.println(status);
        }
    }
}