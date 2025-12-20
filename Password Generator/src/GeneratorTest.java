public class GeneratorTest {

	private final Password password = new Password("Secret");
	private final Alphabet firstAlphabet = new Alphabet(true, false, false, false);
	private final Alphabet secondAlphabet = new Alphabet(false, true, true, true);
	private final Generator generator = new Generator(true, false, false, false);

	public void test1() {
		System.out.println("Test 1: Password toString");
		System.out.println("Expected: Secret");
		System.out.println("Actual: " + password.toString());
		System.out.println("Result: " + ("Secret".equals(password.toString()) ? "PASS" : "FAIL"));
		System.out.println();
	}

	public void test2() {
		System.out.println("Test 2: First alphabet");
		System.out.println("Expected: " + Alphabet.UPPERCASE_LETTERS);
		System.out.println("Actual: " + firstAlphabet.getAlphabet());
		System.out.println(
				"Result: " + (Alphabet.UPPERCASE_LETTERS.equals(firstAlphabet.getAlphabet()) ? "PASS" : "FAIL"));
		System.out.println();
	}

	public void test3() {
		String expected = Alphabet.LOWERCASE_LETTERS + Alphabet.NUMBERS + Alphabet.SYMBOLS;
		System.out.println("Test 3: Second alphabet");
		System.out.println("Expected: " + expected);
		System.out.println("Actual: " + secondAlphabet.getAlphabet());
		System.out.println("Result: " + (expected.equals(secondAlphabet.getAlphabet()) ? "PASS" : "FAIL"));
		System.out.println();
	}

	public void test4() {
		System.out.println("Test 4: Generator alphabet");
		System.out.println("Expected: " + Alphabet.UPPERCASE_LETTERS);
		System.out.println("Actual: " + generator.alphabet.getAlphabet());
		System.out.println(
				"Result: " + (Alphabet.UPPERCASE_LETTERS.equals(generator.alphabet.getAlphabet()) ? "PASS" : "FAIL"));
		System.out.println();
	}

	public void test5() {
		System.out.println("Test 5: Alphabet length");
		System.out.println("Expected: 26");
		System.out.println("Actual: " + generator.alphabet.getAlphabet().length());
		System.out.println("Result: " + (generator.alphabet.getAlphabet().length() == 26 ? "PASS" : "FAIL"));
		System.out.println();
	}

	public static void main(String[] args) {
		GeneratorTest test = new GeneratorTest();
		test.test1();
		test.test2();
		test.test3();
		test.test4();
		test.test5();
		System.out.println("All tests completed.");
	}
}