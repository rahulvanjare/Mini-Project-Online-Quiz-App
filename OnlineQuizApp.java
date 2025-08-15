package Task8;

import java.util.*;

class Question {
	String question ;
	String[] options ;
	int correctAnswer;
	
	Question(String question , String[] options , int coorectAnswer) {
		this.question = question;
		this.options = options ;
		this.correctAnswer = coorectAnswer;
	}
	
}

public class OnlineQuizApp {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int score = 0;
		
		List<Question> questions = new ArrayList<>();
		questions.add(new Question("Which language is used for Android development?",
                new String[]{"1. Java", "2. Python", "3. C#", "4. Swift"}, 1));

        questions.add(new Question("Which keyword is used to inherit a class in Java?",
                new String[]{"1. super", "2. extends", "3. implements", "4. this"}, 2));

        questions.add(new Question("Which collection stores unique elements in Java?",
                new String[]{"1. List", "2. Map", "3. Set", "4. Array"}, 3));

        // Step 2: Loop through questions
        for (Question q : questions) {
            System.out.println("\n" + q.question);
            for (String option : q.options) {
                System.out.println(option);
            }
            System.out.print("Enter your answer (1-4): ");
            int answer = sc.nextInt();

            if (answer == q.correctAnswer) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong! Correct answer is: " + q.correctAnswer);
            }
        }
		
	}

}
