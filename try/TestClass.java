
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TestClass {

    static List<String> tokens;
    static int pos = 0;

    // --------------------------------------------------
    // 1. TOKENIZATION
    // --------------------------------------------------

    static List<String> tokenize(String expression) {

        List<String> result = new ArrayList<>();

        Matcher matcher = Pattern.compile("\\d+|[xy*+()]").matcher(expression);

        while (matcher.find()) {
            result.add(matcher.group());
        }

        return result;

    }

    // --------------------------------------------------
    // 2. PARSER
    // --------------------------------------------------

    // Handles addition (+)
    static Map<String, Integer> parseSum() {

        Map<String, Integer> result = parseTerm();

        while (pos < tokens.size()
                && tokens.get(pos).equals("+")) {

            pos++;

            Map<String, Integer> right = parseTerm();

            result = add(result, right);
        }

        return result;
    }

    // Handles multiplication (*)
    static Map<String, Integer> parseTerm() {

        Map<String, Integer> result = parseFactor();

        while (pos < tokens.size()
                && tokens.get(pos).equals("*")) {

            pos++;

            Map<String, Integer> right = parseFactor();

            result = multiply(result, right);
        }

        return result;
    }

    // Handles numbers, variables and brackets
    static Map<String, Integer> parseFactor() {

        String t = tokens.get(pos++);

        if (t.equals("(")) {

            Map<String, Integer> value = parseSum();

            if (pos >= tokens.size()
                    || !tokens.get(pos).equals(")")) {
                throw new IllegalArgumentException(
                        "Missing closing bracket");
            }

            pos++;

            return value;
        }

        if (t.equals("x")) {
            return variable(1, 0);
        }

        if (t.equals("y")) {
            return variable(0, 1);
        }

        return constant(Integer.parseInt(t));
    }

    // --------------------------------------------------
    // 3. POLYNOMIAL REPRESENTATION
    // --------------------------------------------------

    // Key format: "xPower,yPower"
    // Example: "2,1" represents x^2 * y

    static Map<String, Integer> constant(int value) {

        Map<String, Integer> result = new HashMap<>();

        if (value != 0) {
            result.put("0,0", value);
        }

        return result;
    }

    static Map<String, Integer> variable(int x, int y) {

        Map<String, Integer> result = new HashMap<>();

        result.put(x + "," + y, 1);

        return result;
    }

    static int[] parseKey(String key) {

        String[] parts = key.split(",");

        return new int[] {
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        };
    }

    // --------------------------------------------------
    // 4. ADDITION
    // --------------------------------------------------

    static Map<String, Integer> add(
            Map<String, Integer> a,
            Map<String, Integer> b) {

        Map<String, Integer> result = new HashMap<>(a);

        for (String key : b.keySet()) {

            int value = result.getOrDefault(key, 0) + b.get(key);

            if (value == 0) {
                result.remove(key);
            } else {
                result.put(key, value);
            }
        }

        return result;
    }

    // --------------------------------------------------
    // 5. MULTIPLICATION
    // --------------------------------------------------

    static Map<String, Integer> multiply(
            Map<String, Integer> a,
            Map<String, Integer> b) {

        Map<String, Integer> result = new HashMap<>();

        for (String ka : a.keySet()) {

            for (String kb : b.keySet()) {

                int[] pa = parseKey(ka);
                int[] pb = parseKey(kb);

                // Add x powers
                int x = pa[0] + pb[0];

                // Add y powers
                int y = pa[1] + pb[1];

                // Maximum total degree is 2
                if (x + y > 2) {
                    throw new IllegalArgumentException(
                            "Degree greater than 2");
                }

                String key = x + "," + y;

                // Multiply coefficients
                int coefficient = a.get(ka) * b.get(kb);

                // Combine like terms
                int value = result.getOrDefault(key, 0)
                        + coefficient;

                if (value == 0) {
                    result.remove(key);
                } else {
                    result.put(key, value);
                }
            }
        }

        return result;
    }

    // --------------------------------------------------
    // 6. NORMAL OPERATION COST
    // --------------------------------------------------

    static int cost(Map<String, Integer> poly) {

        // N terms need N - 1 additions
        int operations = Math.max(0, poly.size() - 1);

        for (String key : poly.keySet()) {

            int[] powers = parseKey(key);

            int degree = powers[0] + powers[1];

            // Multiplications between variables
            if (degree > 0) {
                operations += degree - 1;
            }

            // Multiplication by a coefficient.
            // A constant term itself needs no multiplication.
            if (degree > 0 && poly.get(key) != 1) {
                operations++;
            }
        }

        return operations;
    }

    // --------------------------------------------------
    // 7. OPTIMIZATION
    // --------------------------------------------------

    static int optimize(Map<String, Integer> poly) {

        // Initial answer: normal operation cost
        int answer = cost(poly);

        List<String> keys = new ArrayList<>(poly.keySet());

        int n = keys.size();

        // Try every non-empty subset
        for (int mask = 1; mask < (1 << n); mask++) {

            Map<String, Integer> part = new HashMap<>();

            Map<String, Integer> remaining = new HashMap<>();

            for (int i = 0; i < n; i++) {

                if ((mask & (1 << i)) != 0) {

                    part.put(
                            keys.get(i),
                            poly.get(keys.get(i)));

                } else {

                    remaining.put(
                            keys.get(i),
                            poly.get(keys.get(i)));
                }
            }

            // Check whether selected terms can be factorised
            int factorizedCost = factorCost(part);

            if (factorizedCost == Integer.MAX_VALUE) {
                continue;
            }

            int total = factorizedCost;

            // Add the cost of the remaining terms
            if (!remaining.isEmpty()) {

                total += cost(remaining);

                // Addition between factorised part
                // and remaining part
                total++;
            }

            answer = Math.min(answer, total);
        }

        return answer;
    }

    // --------------------------------------------------
    // 8. FACTOR COST
    // --------------------------------------------------

    static int factorCost(Map<String, Integer> poly) {

        int best = Integer.MAX_VALUE;

        // Form 1
        best = Math.min(best, form1(poly));

        // Form 2
        best = Math.min(best, form2(poly));

        // Form 3
        best = Math.min(best, form3(poly));

        // Try Form 3 after exchanging x and y
        Map<String, Integer> swapped = swapXY(poly);

        best = Math.min(best, form3(swapped));

        return best;
    }

    // --------------------------------------------------
    // 9. CHECK ALLOWED POLYNOMIAL TERMS
    // --------------------------------------------------

    static boolean onlyKeys(
            Map<String, Integer> poly,
            String... allowed) {

        Set<String> allowedSet = new HashSet<>(Arrays.asList(allowed));

        for (String key : poly.keySet()) {

            if (!allowedSet.contains(key)) {
                return false;
            }
        }

        return true;
    }

    // --------------------------------------------------
    // 10. FORM 1
    //
    // (px + q)(rx + s)
    //
    // pr = coefficient of x^2
    // ps + qr = coefficient of x
    // qs = constant
    // --------------------------------------------------

    static int form1(Map<String, Integer> poly) {

        if (!onlyKeys(poly, "2,0", "1,0", "0,0")) {
            return Integer.MAX_VALUE;
        }

        int a = poly.getOrDefault("2,0", 0);
        int b = poly.getOrDefault("1,0", 0);
        int c = poly.getOrDefault("0,0", 0);

        if (a == 0) {
            return Integer.MAX_VALUE;
        }

        int best = Integer.MAX_VALUE;

        for (int p : divisors(a)) {

            int r = a / p;

            Set<Integer> candidates = new HashSet<>();

            if (c != 0) {

                candidates.addAll(divisors(c));

            } else {

                // If c = 0, either q = 0 or s = 0
                candidates.add(0);

                if (b % r == 0) {
                    candidates.add(b / r);
                }
            }

            for (int q : candidates) {

                int numerator = b - q * r;

                if (numerator % p != 0) {
                    continue;
                }

                int s = numerator / p;

                if (q * s != c) {
                    continue;
                }

                int current = linearCost(p, 0, q)
                        + linearCost(r, 0, s)
                        + 1;

                best = Math.min(best, current);
            }
        }

        return best;
    }

    // --------------------------------------------------
    // 11. FORM 2
    //
    // (px + q)(ry + s)
    //
    // pr = coefficient of xy
    // ps = coefficient of x
    // qr = coefficient of y
    // qs = constant
    // --------------------------------------------------

    static int form2(Map<String, Integer> poly) {

        if (!onlyKeys(
                poly, "1,1", "1,0", "0,1", "0,0")) {
            return Integer.MAX_VALUE;
        }

        int a = poly.getOrDefault("1,1", 0);
        int b = poly.getOrDefault("1,0", 0);
        int c = poly.getOrDefault("0,1", 0);
        int d = poly.getOrDefault("0,0", 0);

        if (a == 0) {
            return Integer.MAX_VALUE;
        }

        int best = Integer.MAX_VALUE;

        for (int p : divisors(a)) {

            int r = a / p;

            if (b % p != 0) {
                continue;
            }

            int s = b / p;

            if (c % r != 0) {
                continue;
            }

            int q = c / r;

            if (q * s != d) {
                continue;
            }

            int current = linearCost(p, 0, q)
                    + linearCost(0, r, s)
                    + 1;

            best = Math.min(best, current);
        }

        return best;
    }

    // --------------------------------------------------
    // 12. FORM 3
    //
    // (px + qy)(rx + s)
    //
    // pr = coefficient of x^2
    // ps = coefficient of x
    // qr = coefficient of xy
    // qs = coefficient of y
    // --------------------------------------------------

    static int form3(Map<String, Integer> poly) {

        if (!onlyKeys(
                poly, "2,0", "1,0", "1,1", "0,1")) {
            return Integer.MAX_VALUE;
        }

        int a = poly.getOrDefault("2,0", 0);
        int b = poly.getOrDefault("1,0", 0);
        int c = poly.getOrDefault("1,1", 0);
        int d = poly.getOrDefault("0,1", 0);

        if (a == 0) {
            return Integer.MAX_VALUE;
        }

        int best = Integer.MAX_VALUE;

        for (int p : divisors(a)) {

            int r = a / p;

            if (b % p != 0) {
                continue;
            }

            int s = b / p;

            if (c % r != 0) {
                continue;
            }

            int q = c / r;

            if (q * s != d) {
                continue;
            }

            int current = linearCost(p, q, 0)
                    + linearCost(r, 0, s)
                    + 1;

            best = Math.min(best, current);
        }

        return best;
    }

    // --------------------------------------------------
    // 13. COST OF A LINEAR BRACKET
    //
    // xCoeff*x + yCoeff*y + constant
    // --------------------------------------------------

    static int linearCost(
            int xCoeff,
            int yCoeff,
            int constant) {

        int operations = 0;
        int terms = 0;

        if (xCoeff != 0) {

            terms++;

            if (xCoeff != 1) {
                operations++;
            }
        }

        if (yCoeff != 0) {

            terms++;

            if (yCoeff != 1) {
                operations++;
            }
        }

        if (constant != 0) {
            terms++;
        }

        // Add the non-zero terms
        operations += Math.max(0, terms - 1);

        return operations;
    }

    // --------------------------------------------------
    // 14. GET POSITIVE AND NEGATIVE DIVISORS
    // --------------------------------------------------

    static List<Integer> divisors(int number) {

        Set<Integer> result = new HashSet<>();

        long n = Math.abs((long) number);

        if (n == 0) {
            return new ArrayList<>();
        }

        for (long i = 1; i * i <= n; i++) {

            if (n % i == 0) {

                int d1 = (int) i;
                int d2 = (int) (n / i);

                result.add(d1);
                result.add(-d1);

                result.add(d2);
                result.add(-d2);
            }
        }

        return new ArrayList<>(result);
    }

    // --------------------------------------------------
    // 15. SWAP X AND Y
    // --------------------------------------------------

    static Map<String, Integer> swapXY(
            Map<String, Integer> poly) {

        Map<String, Integer> result = new HashMap<>();

        for (String key : poly.keySet()) {

            int[] powers = parseKey(key);

            int x = powers[0];
            int y = powers[1];

            String newKey = y + "," + x;

            result.put(newKey, poly.get(key));
        }

        return result;
    }

    // --------------------------------------------------
    // 16. MAIN METHOD
    // --------------------------------------------------

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String expression = sc.nextLine().replaceAll("\\s+", "");

        tokens = tokenize(expression);

        pos = 0;

        Map<String, Integer> polynomial = parseSum();

        if (pos != tokens.size()) {
            throw new IllegalArgumentException("Invalid expression");
        }

        int answer = optimize(polynomial);

        System.out.println(answer);

        sc.close();
    }
}
