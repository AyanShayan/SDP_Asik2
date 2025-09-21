public class AbstractFactory {
    public static void main(String[] args) {
        LearningFactory factory;

        String courseType = "OOP";

        if (courseType.equalsIgnoreCase("STEM")) {
            factory = new StemLearningFactory();
        } else {
            factory = new OopLearningFactory();
        }

        Quiz quiz = factory.createQuiz();
        Video video = factory.createVideo();

        quiz.start();
        video.play();
    }
}