import java.util.ArrayList;

public class Gradebook
	{
		static ArrayList<Student> gradebook = new ArrayList<Student>();

		public static void createStudents()
			{

				gradebook.add(new Student("Caleb", 95));
				gradebook.add(new Student("Stacy", 88));
				gradebook.add(new Student("Adrian", 72));
			}

		public static void workWithConstructor()
			{
				double gradeTotal = 0;
				for (Student s : gradebook)
					{
						gradeTotal += s.getGrade();
						System.out.println(s.getName() + " has a " + s.getGrade());
					}
				System.out.println("The class has an average grade of " + gradeTotal / (gradebook.size()));

			}

		public static void runProblem3()
			{
				createStudents();
				workWithConstructor();
			}

	}
