package com.quiz.util;

import com.quiz.dao.QuestionDAO;
import com.quiz.model.Question;

public class SeedQuestions {
    public static void main(String[] args) {
        addQuestions();
    }

    public static void addQuestions() {
        try {
            // Level 0 – Beginner
            Question q1 = new Question();
            q1.setLevel(0);
            q1.setQuestionText("Which of these is a valid Java identifier?");
            q1.setOptionA("1variable");
            q1.setOptionB("_myVar");
            q1.setOptionC("my-var");
            q1.setOptionD("my var");
            q1.setCorrectOption("B");
            q1.setHint("Identifiers cannot start with a digit and cannot contain spaces or hyphens.");
            QuestionDAO.addQuestion(q1);

            Question q2 = new Question();
            q2.setLevel(0);
            q2.setQuestionText("What is the extension of Java bytecode files?");
            q2.setOptionA(".java");
            q2.setOptionB(".class");
            q2.setOptionC(".exe");
            q2.setOptionD(".txt");
            q2.setCorrectOption("B");
            q2.setHint("Compiled Java code produces .class files.");
            QuestionDAO.addQuestion(q2);

            // Level 1 – Beginner
            Question q3 = new Question();
            q3.setLevel(1);
            q3.setQuestionText("Which of these is a primitive data type in Java?");
            q3.setOptionA("String");
            q3.setOptionB("int");
            q3.setOptionC("ArrayList");
            q3.setOptionD("Scanner");
            q3.setCorrectOption("B");
            q3.setHint("Primitives: int, float, double, char, boolean, byte, short, long.");
            QuestionDAO.addQuestion(q3);

            Question q4 = new Question();
            q4.setLevel(1);
            q4.setQuestionText("What is the default value of a boolean variable in Java?");
            q4.setOptionA("true");
            q4.setOptionB("false");
            q4.setOptionC("0");
            q4.setOptionD("null");
            q4.setCorrectOption("B");
            q4.setHint("Default boolean value is always false.");
            QuestionDAO.addQuestion(q4);

            // Level 2 – Intermediate
            Question q5 = new Question();
            q5.setLevel(2);
            q5.setQuestionText("What is the output of: System.out.println(5 + 2 * 3); ?");
            q5.setOptionA("21");
            q5.setOptionB("11");
            q5.setOptionC("17");
            q5.setOptionD("15");
            q5.setCorrectOption("B");
            q5.setHint("Remember operator precedence: * before +.");
            QuestionDAO.addQuestion(q5);

            Question q6 = new Question();
            q6.setLevel(2);
            q6.setQuestionText("Which keyword is used for decision making in Java?");
            q6.setOptionA("switch");
            q6.setOptionB("loop");
            q6.setOptionC("class");
            q6.setOptionD("method");
            q6.setCorrectOption("A");
            q6.setHint("Common decision keywords: if, else, switch.");
            QuestionDAO.addQuestion(q6);

            // Level 3 – Loops & Arrays
            Question q7 = new Question();
            q7.setLevel(3);
            q7.setQuestionText("How many times will this loop execute? for(int i=0;i<5;i++) { System.out.print(i); }");
            q7.setOptionA("4");
            q7.setOptionB("5");
            q7.setOptionC("6");
            q7.setOptionD("Infinite");
            q7.setCorrectOption("B");
            q7.setHint("Loop runs while i<5, starting from 0.");
            QuestionDAO.addQuestion(q7);

            Question q8 = new Question();
            q8.setLevel(3);
            q8.setQuestionText("Which of these declares an array of integers?");
            q8.setOptionA("int arr[] = new int[5];");
            q8.setOptionB("int arr = new int[5];");
            q8.setOptionC("array arr = new int[5];");
            q8.setOptionD("int arr = 5[];");
            q8.setCorrectOption("A");
            q8.setHint("Correct syntax: type[] name = new type[size];");
            QuestionDAO.addQuestion(q8);

            // Level 4 – OOP Concepts
            Question q9 = new Question();
            q9.setLevel(4);
            q9.setQuestionText("Which concept allows code reusability in Java?");
            q9.setOptionA("Inheritance");
            q9.setOptionB("Polymorphism");
            q9.setOptionC("Encapsulation");
            q9.setOptionD("Abstraction");
            q9.setCorrectOption("A");
            q9.setHint("Extending classes allows reusability.");
            QuestionDAO.addQuestion(q9);

            Question q10 = new Question();
            q10.setLevel(4);
            q10.setQuestionText("Which keyword is used to prevent method overriding?");
            q10.setOptionA("super");
            q10.setOptionB("final");
            q10.setOptionC("static");
            q10.setOptionD("private");
            q10.setCorrectOption("B");
            q10.setHint("final methods cannot be overridden.");
            QuestionDAO.addQuestion(q10);

            // Level 5 – Exception & I/O
            Question q11 = new Question();
            q11.setLevel(5);
            q11.setQuestionText("Which block is used to handle exceptions?");
            q11.setOptionA("try");
            q11.setOptionB("catch");
            q11.setOptionC("finally");
            q11.setOptionD("throw");
            q11.setCorrectOption("A");
            q11.setHint("Exceptions are caught using try-catch blocks.");
            QuestionDAO.addQuestion(q11);

            Question q12 = new Question();
            q12.setLevel(5);
            q12.setQuestionText("Which class is used to read files in Java?");
            q12.setOptionA("FileReader");
            q12.setOptionB("FileWriter");
            q12.setOptionC("BufferedWriter");
            q12.setOptionD("PrintWriter");
            q12.setCorrectOption("A");
            q12.setHint("Use FileReader or BufferedReader for reading text files.");
            QuestionDAO.addQuestion(q12);

            // Level 6 – Strings & Methods
            Question q13 = new Question();
            q13.setLevel(6);
            q13.setQuestionText("Which method is used to find length of a string?");
            q13.setOptionA("length()");
            q13.setOptionB("size()");
            q13.setOptionC("getLength()");
            q13.setOptionD("count()");
            q13.setCorrectOption("A");
            q13.setHint("Strings use length(), arrays use length.");
            QuestionDAO.addQuestion(q13);

            Question q14 = new Question();
            q14.setLevel(6);
            q14.setQuestionText("Which keyword is used to return a value from a method?");
            q14.setOptionA("return");
            q14.setOptionB("break");
            q14.setOptionC("exit");
            q14.setOptionD("yield");
            q14.setCorrectOption("A");
            q14.setHint("Use return to send value back from a method.");
            QuestionDAO.addQuestion(q14);

            // Level 7 – Intermediate OOP
            Question q15 = new Question();
            q15.setLevel(7);
            q15.setQuestionText("Which of these is an example of polymorphism?");
            q15.setOptionA("Method overloading");
            q15.setOptionB("Inheritance");
            q15.setOptionC("Encapsulation");
            q15.setOptionD("Abstraction");
            q15.setCorrectOption("A");
            q15.setHint("Same method name, different parameters = polymorphism.");
            QuestionDAO.addQuestion(q15);

            Question q16 = new Question();
            q16.setLevel(7);
            q16.setQuestionText("What is the purpose of the 'super' keyword?");
            q16.setOptionA("Access parent class members");
            q16.setOptionB("Call static method");
            q16.setOptionC("Create object");
            q16.setOptionD("Override method");
            q16.setCorrectOption("A");
            q16.setHint("Use super to access parent class members or constructor.");
            QuestionDAO.addQuestion(q16);

            // Level 8 – Collections
            Question q17 = new Question();
            q17.setLevel(8);
            q17.setQuestionText("Which interface is implemented by ArrayList?");
            q17.setOptionA("List");
            q17.setOptionB("Set");
            q17.setOptionC("Map");
            q17.setOptionD("Queue");
            q17.setCorrectOption("A");
            q17.setHint("ArrayList implements List interface.");
            QuestionDAO.addQuestion(q17);

            Question q18 = new Question();
            q18.setLevel(8);
            q18.setQuestionText("Which collection does not allow duplicate elements?");
            q18.setOptionA("ArrayList");
            q18.setOptionB("HashSet");
            q18.setOptionC("LinkedList");
            q18.setOptionD("Vector");
            q18.setCorrectOption("B");
            q18.setHint("Set interface does not allow duplicates.");
            QuestionDAO.addQuestion(q18);

            // Level 9 – Advanced Loops
            Question q19 = new Question();
            q19.setLevel(9);
            q19.setQuestionText("What does 'break' keyword do inside loops?");
            q19.setOptionA("Exits loop immediately");
            q19.setOptionB("Skips current iteration");
            q19.setOptionC("Pauses loop");
            q19.setOptionD("Continues loop");
            q19.setCorrectOption("A");
            q19.setHint("break exits the loop completely.");
            QuestionDAO.addQuestion(q19);

            Question q20 = new Question();
            q20.setLevel(9);
            q20.setQuestionText("Which loop is guaranteed to execute at least once?");
            q20.setOptionA("for");
            q20.setOptionB("while");
            q20.setOptionC("do-while");
            q20.setOptionD("foreach");
            q20.setCorrectOption("C");
            q20.setHint("do-while executes body first, then checks condition.");
            QuestionDAO.addQuestion(q20);

            System.out.println("20 Java questions added successfully!");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
