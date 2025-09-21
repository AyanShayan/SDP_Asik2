interface Quiz {
    void start();
}

interface Video {
    void play();
}

class StemQuiz implements Quiz {
    @Override
    public void start() {
        System.out.println("Starting a STEM Quiz with problem-solving tasks...");
    }
}

class StemVideo implements Video {
    @Override
    public void play() {
        System.out.println("Playing a STEM Video with scientific explanations...");
    }
}

class OopQuiz implements Quiz {
    @Override
    public void start() {
        System.out.println("Starting an OOP Quiz with class and object questions...");
    }
}

class OopVideo implements Video {
    @Override
    public void play() {
        System.out.println("Playing an OOP Video with design pattern explanations...");
    }
}

interface LearningFactory {
    Quiz createQuiz();
    Video createVideo();
}

class StemLearningFactory implements LearningFactory {
    @Override
    public Quiz createQuiz() {
        return new StemQuiz();
    }

    @Override
    public Video createVideo() {
        return new StemVideo();
    }
}

class OopLearningFactory implements LearningFactory {
    @Override
    public Quiz createQuiz() {
        return new OopQuiz();
    }

    @Override
    public Video createVideo() {
        return new OopVideo();
    }
}