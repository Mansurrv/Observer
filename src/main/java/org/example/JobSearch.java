package org.example;

public class JobSearch {
    public static void main(String[] args) {
        JobFitness job = new JobFitness();

        job.addVacancy("Junior Fitness Coach");
        job.addVacancy("Senior Fitness Coach");
        job.addVacancy("Nutrition");

        Observer firstSubscriber = new Subscriber("Mansur Serikbay");
        Observer secondSubscriber = new Subscriber("Ernur Serikbay");

        job.addObserver(firstSubscriber);
        job.addObserver(secondSubscriber);

        job.addVacancy("Cleaner");

        job.removeVacancy("Junior Fitness Coach");
    }
}
