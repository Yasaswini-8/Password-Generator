public class ProperGeneratorTest {

    private final Password password = new Password("Secret");
    private final Alphabet firstAlphabet = new Alphabet(true, false, false, false);
    private final Alphabet secondAlphabet = new Alphabet(false, true, true, true);
    private final Generator generator = new Generator(true, false, false, false);

    public void testPasswordToString() {
        System.out.println("Test: Password toString");
        System.out.println("Expected: Secret");
        System.out.println("Actual: " + password.toString());
        System.out.println("Result: " + ("Secret".equals(password.toString()) ? "PASS" : "FAIL"));
        System.out.println();
    }

    public void testFirstAlphabet() {
        System.out.println("Test: First alphabet");
        System.out.println("Expected: " + Alphabet.UPPERCASE_LETTERS);
        System.out.println("Actual: " + firstAlphabet.getAlphabet());
        System.out.println(
                "Result: " + (Alphabet.UPPERCASE_LETTERS.equals(firstAlphabet.getAlphabet()) ? "PASS" : "FAIL"));
        System.out.println();
    }

    public void testSecondAlphabet() {
        String expected = Alphabet.LOWERCASE_LETTERS + Alphabet.NUMBERS + Alphabet.SYMBOLS;
        System.out.println("Test: Second alphabet");
        System.out.println("Expected: " + expected);
        System.out.println("Actual: " + secondAlphabet.getAlphabet());
        System.out.println("Result: " + (expected.equals(secondAlphabet.getAlphabet()) ? "PASS" : "FAIL"));
        System.out.println();
    }

    public void testGeneratorAlphabet() {
        System.out.println("Test: Generator alphabet");
        System.out.println("Expected: " + Alphabet.UPPERCASE_LETTERS);
        System.out.println("Actual: " + generator.alphabet.getAlphabet());
        System.out.println(
                "Result: " + (Alphabet.UPPERCASE_LETTERS.equals(generator.alphabet.getAlphabet()) ? "PASS" : "FAIL"));
        System.out.println();
    }

    public void testAlphabetLength() {
        System.out.println("Test: Alphabet length");
        System.out.println("Expected: 26");
        System.out.println("Actual: " + generator.alphabet.getAlphabet().length());
        System.out.println("Result: " + (generator.alphabet.getAlphabet().length() == 26 ? "PASS" : "FAIL"));
        System.out.println();
    }

    public static void main(String[] args) {
        ProperGeneratorTest test = new ProperGeneratorTest();
        test.testPasswordToString();
        test.testFirstAlphabet();
        test.testSecondAlphabet();
        test.testGeneratorAlphabet();
        test.testAlphabetLength();
        System.out.println("All tests completed.");
    }
}