package teme.w03_recap;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.Timeout;
import org.junit.runner.RunWith;
import teme.util.plugin.Grade;
import teme.util.plugin.GradeRunner;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

/**
 * MAX GRADE: 8p
 */
@RunWith(GradeRunner.class)
public class Ex2_CheckPrimeTest {

    @Rule
    public Timeout globalTimeout = Timeout.seconds(30); // max running time allowed per each test method

    @Test
    @Grade(3)
    public void isPrime_testSomePrimeNumbers() {
        //from: https://www.mathsisfun.com/numbers/prime-numbers-to-10k.html
        assertTrue(Ex2_CheckPrime.isPrime(2));
        assertTrue(Ex2_CheckPrime.isPrime(3));
        assertTrue(Ex2_CheckPrime.isPrime(7));
        assertTrue(Ex2_CheckPrime.isPrime(11));
        assertTrue(Ex2_CheckPrime.isPrime(13));
        assertTrue(Ex2_CheckPrime.isPrime(47));
        assertTrue(Ex2_CheckPrime.isPrime(53));
        assertTrue(Ex2_CheckPrime.isPrime(127));
        assertTrue(Ex2_CheckPrime.isPrime(283));
        assertTrue(Ex2_CheckPrime.isPrime(467));
        assertTrue(Ex2_CheckPrime.isPrime(577));
        assertTrue(Ex2_CheckPrime.isPrime(769));
        assertTrue(Ex2_CheckPrime.isPrime(877));
        assertTrue(Ex2_CheckPrime.isPrime(983));
        assertTrue(Ex2_CheckPrime.isPrime(1_087));
        assertTrue(Ex2_CheckPrime.isPrime(9_857));
        assertTrue(Ex2_CheckPrime.isPrime(10_007));
        assertTrue(Ex2_CheckPrime.isPrime(21_503));
        assertTrue(Ex2_CheckPrime.isPrime(31_271));
        assertTrue(Ex2_CheckPrime.isPrime(58_109));
        assertTrue(Ex2_CheckPrime.isPrime(89_867));
        assertTrue(Ex2_CheckPrime.isPrime(99_991));
    }

    @Test
    @Grade(1)
    public void isPrime_testSomeHugePrimeNumbers() {
        assertTrue(Ex2_CheckPrime.isPrime(953_567));
        assertTrue(Ex2_CheckPrime.isPrime(999_983));
        assertTrue(Ex2_CheckPrime.isPrime(100_000_007));
        assertTrue(Ex2_CheckPrime.isPrime(999_999_937));
        assertTrue(Ex2_CheckPrime.isPrime(2_147_483_647)); //Integer.MAX_VALUE
    }

    @Test
    @Grade(3)
    public void isPrime_testSomeNonPrimeNumbers() {

        //simple ones
        assertFalse(Ex2_CheckPrime.isPrime(1));
        assertFalse(Ex2_CheckPrime.isPrime(4));
        assertFalse(Ex2_CheckPrime.isPrime(12));

        //bigger ones
        assertFalse(Ex2_CheckPrime.isPrime(10003));
        assertFalse(Ex2_CheckPrime.isPrime(46311));

        //some with prime factors
        assertFalse(Ex2_CheckPrime.isPrime(13 * 47));
        assertFalse(Ex2_CheckPrime.isPrime(383 * 1087));
        assertFalse(Ex2_CheckPrime.isPrime(10007 * 10007));
        assertFalse(Ex2_CheckPrime.isPrime(769 * 99991));
        assertFalse(Ex2_CheckPrime.isPrime(127 * 89867));

        assertFalse(Ex2_CheckPrime.isPrime(108389));
    }

    @Test
    @Grade(1)
    public void isPrime_testSomeHugeNonPrimeNumbers() {
        assertFalse(Ex2_CheckPrime.isPrime(21503 * 21503));
        assertFalse(Ex2_CheckPrime.isPrime(31271 * 58109));
        assertFalse(Ex2_CheckPrime.isPrime(46337 * 46327));

        assertFalse(Ex2_CheckPrime.isPrime(215_180_521));
        assertFalse(Ex2_CheckPrime.isPrime(977_875_441));
        assertFalse(Ex2_CheckPrime.isPrime(999_999_939));
        assertFalse(Ex2_CheckPrime.isPrime(1_817_126_539));
        assertFalse(Ex2_CheckPrime.isPrime(2_147_117_569));
    }
}
