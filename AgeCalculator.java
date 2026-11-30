import java.time.LocalDate;
import java.time.Period;

public class AgeCalculator {

    public static void main(String[] args) {

        LocalDate dob = LocalDate.of(2005, 5, 15);

        LocalDate today = LocalDate.now();

        Period age = Period.between(dob, today);

        System.out.println("Years: " + age.getYears());

        System.out.println("Months: " + age.getMonths());

        System.out.println("Days: " + age.getDays());
    }
}