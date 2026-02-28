package week_1_assessment_1;

import java.util.List;

class TrainingReport {
    private List<Trainee> trainees;

    public TrainingReport(List<Trainee> trainees) {
        this.trainees = trainees;
    }

    public void printReport() {
        System.out.println("Trainee Details:");

        Trainee topTrainee = null;
        double topScore = -1;

        for (Trainee t : trainees) {
            t.displayDetails();
            double score = t.calculateProgressScore();
            System.out.println("Progress Score: " + score);
            System.out.println();

            if (score > topScore) {
                topScore = score;
                topTrainee = t;
            }
        }

        System.out.println("Top Performer:");
        if (topTrainee != null) {
            System.out.println(topTrainee.getName() + " with a score of " + topScore);
        }
    }
}
