package teme.w14_web2.prime_numbers;

import spark.Request;
import spark.Response;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import static spark.Spark.get;
import static spark.Spark.post;

public class PrimeNumbersTable {
    public static void main(String[] args) {
        get("/primes", PrimeNumbersTable::showHomePage);
        post("/primes", PrimeNumbersTable::handleHomePage);
    }

    private static String showHomePage(Request request, Response response) {
        Map<String, Object> model = new HashMap<>();
        return SparkUtil.render(model, "w14_web/prime_numbers.vm");
    }

    private static String handleHomePage(Request request, Response response) {
        Map<String, Object> model = new HashMap<>();
        int lowerLimit = Integer.parseInt(request.queryParams("lowerlimit"));
        int upperLimit = Integer.parseInt(request.queryParams("upperlimit"));

        int numberOfPrimeNumbers = getNumberOfPrimeNumbers(lowerLimit, upperLimit);
        model.put("Numbers", numberOfPrimeNumbers);

        long startTime = System.currentTimeMillis();
        List<Integer> primeNumbers = getPrimeNumbers(lowerLimit, upperLimit);
        long endTime = System.currentTimeMillis();
        long diffTime = endTime - startTime;
        model.put("TimeSpent", diffTime);

        model.put("PrimeNumbers", primeNumbers);

        return SparkUtil.render(model, "w14_web/prime_numbers.vm");
    }

    private static List<Integer> getPrimeNumbers(int lowerLimit, int upperLimit) {
        List<Integer> primeNumbers = new ArrayList<>();
        for (int i = lowerLimit; i <= upperLimit; i++) {
            if (checkIfItsPrime(i)) {
                primeNumbers.add(i);
            }
        }
        return primeNumbers;
    }

    private static int getNumberOfPrimeNumbers(int lowerLimit, int upperLimit) {
        int numberOfPrimeNumbers = 0;
        for (int i = lowerLimit; i <= upperLimit; i++) {
            if (checkIfItsPrime(i)) {
                numberOfPrimeNumbers++;
            }
        }
        return numberOfPrimeNumbers;
    }

    private static boolean checkIfItsPrime(int n) {
        if (n == 0 || n == 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

}
