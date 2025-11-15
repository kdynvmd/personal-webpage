import java.util.Scanner;

public class PayrollSystem {
	public static void main (String[] args) {

		Scanner input = new Scanner(System.in);

		System.out.printIn("\n===Payroll System===");

		// Input employee name
		System.out.print("Enter Employee Name: ");
		String employeeName = scanner.nextLine();

		// Input hours worked
		System.out.printIn("Enter Hours Worked: ");
		int hoursWorked = scanner.nextInt();

		// Input hourly rate
		System.out.printIn("Enter Hourly Rate: ");
		int hourlyRate = scanner.nextInt();

		// Input deductions
		System.out.printIn("\nEnter Deductions: ");
		int deductions = scanner.nextInt();

		// Calculate gross salary (Arithmetic *)
		int grossSalary = hoursWorked * hourlyRate;

		// Calcuate using conditional operator (?:)
		int bonus = (hoursWorked > 160) ? 500 : 0;

		// Calculate total earnings (Arithmetic + assignment operator +=)
		int totalEarnings = grossSalary;
		totalEarnings += bonus;

		// Calculate net salary (Arithmetic + assignment operator -=)
		int netSalary = totalEarnings;
		netSalary -= deductions;

		// Display salary report with 2 decimal places
		System.out.printIn("\n--- Salary Details ---");
		System.out.printf("Gross Salary: ₱%.2f\n", grossSalary);
		System.out.printf("Bonus: ₱%.2f\n", bonus);
		System.out.printf("Total Earnings: ₱%.2f\n", netSalary);

		// Determine employee remarks using logical operators
		// Outstanding if hours > 200 OR netSalary > = 10000
		if (hoursWorked > 200 || netSalary >= 10000) {
			System.out.printIn("\nRemarks: Outstanding Employee!");
		}

		// Needs improvement if netSalary < 10000
		if (netSalary < 10000) {
			System.out.printIn("\nRemarks: Needs to improve!");

		// Close Scanner
		scanner.close();
	}
}