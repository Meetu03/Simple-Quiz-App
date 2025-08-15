import java.util.*;

class Question
{
    private final String questionText;
    private final List<String> options;
    private final int correctOption; // 1-based index

    public Question(String questionText, List<String> options, int correctOption)
    {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    public String getQuestionText()
    {
        return questionText;
    }

    public List<String> getOptions()
    {
        return options;
    }

    public boolean isCorrect(int userChoice)
    {
        return userChoice == correctOption;
    }

    public String getCorrectAnswer()
    {
        return options.get(correctOption - 1);
    }
}

class QuizApp
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        // List to store quiz questions
        List<Question> quiz = new ArrayList<>();

        // Adding quiz questions
        quiz.add(new Question(
                "What is the size of int in Java?",
                Arrays.asList("1 byte", "2 bytes", "4 bytes", "8 bytes"),
                3
        ));

        quiz.add(new Question(
                "Which loop executes at least once?",
                Arrays.asList("for", "while", "do-while", "none"),
                3
        ));

        quiz.add(new Question(
                "Which collection stores elements in key-value pairs?",
                Arrays.asList("List", "Set", "Map", "Queue"),3
        ));

        // Shuffle the questions for randomness
        Collections.shuffle(quiz);

        int score = 0;

        System.out.println("===== Welcome to the Online Quiz App =====\n");

        // Loop through questions
        for (Question q : quiz)
        {
            System.out.println(q.getQuestionText());
            List<String> options = q.getOptions();
            for (int i = 0; i < options.size(); i++) {
                System.out.println((i + 1) + ". " + options.get(i));
            }

            System.out.print("Enter your answer (1-" + options.size() + "): ");
            int userChoice;

            // Input validation
            while (true)
            {
                try {
                    userChoice = Integer.parseInt(scanner.nextLine());
                    if (userChoice >= 1 && userChoice <= options.size())
                    {
                        break;
                    }
                    else
                    {
                        System.out.print("Invalid choice! Enter again: ");
                    }
                }
                catch (NumberFormatException e)
                {
                    System.out.print("Invalid input! Enter a number: ");
                }
            }

            // Check answer
            if (q.isCorrect(userChoice))
            {
                System.out.println(" Correct!\n");
                score++;
            }
            else {
                System.out.println(" Wrong! Correct answer: " + q.getCorrectAnswer() + "\n");
            }
        }

        // Display final score
        System.out.println("===== Quiz Completed! =====");
        System.out.println("Your Score: " + score + "/" + quiz.size());

        scanner.close();
    }
}