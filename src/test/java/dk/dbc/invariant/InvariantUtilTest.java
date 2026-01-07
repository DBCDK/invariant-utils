package dk.dbc.invariant;

import org.junit.jupiter.api.Test;

import static org.hamcrest.CoreMatchers.is;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * InvariantUtil unit tests
 * The test methods of this class uses the following naming convention:
 *  unitOfWork_stateUnderTest_expectedBehavior
 */
public class InvariantUtilTest {
    private final String parameterName = "name";
    private final long lower_bound = 0;

    @Test
    public void checkNotNullOrThrow_objectArgIsNull_throws() {
        assertThrows(NullPointerException.class, () -> InvariantUtil.checkNotNullOrThrow(null, parameterName));
    }

    @Test
    public void checkNotNullOrThrow_objectArgIsNonNull_returnsObject() {
        final Object object = new Object();
        final Object returnedObject = InvariantUtil.checkNotNullOrThrow(object, parameterName);
        assertThat(returnedObject, is(object));
    }

    @Test
    public void checkNotNullNotEmptyOrThrow_stringObjectArgIsNull_throws() {
        assertThrows(NullPointerException.class, () -> InvariantUtil.checkNotNullNotEmptyOrThrow(null, parameterName));
    }

    @Test
    public void checkNotNullNotEmptyOrThrow_stringObjectArgIsEmpty_throws() {
        assertThrows(IllegalArgumentException.class, () -> InvariantUtil.checkNotNullNotEmptyOrThrow("", parameterName));
    }

    @Test
    public void checkNotNullNotEmptyOrThrow_stringObjectArgIsNonEmpty_returnsObject() {
        final String object = "string";
        final String returnedObject = InvariantUtil.checkNotNullOrThrow(object, parameterName);
        assertThat(returnedObject, is(object));
    }

    @Test
    public void checkLowerBoundOrThrow_valueArgIsLessThan_throws() {
        assertThrows(IllegalArgumentException.class, () -> InvariantUtil.checkLowerBoundOrThrow(-42, parameterName, lower_bound));
    }

    @Test
    public void checkLowerBoundOrThrow_valueArgEqualsBound_returnsValue() {
        assertThat(InvariantUtil.checkLowerBoundOrThrow(lower_bound, parameterName, lower_bound), is(lower_bound));
    }

    @Test
    public void checkLowerBoundOrThrow_valueArgIsAboveBound_returnsValue() {
        final long expectedValue = 42L;
        assertThat(InvariantUtil.checkLowerBoundOrThrow(expectedValue, parameterName, lower_bound), is(expectedValue));
    }

    @Test
    public void checkIntLowerBoundOrThrow_valueArgIsLessThan_throws() {
        assertThrows(IllegalArgumentException.class, () -> InvariantUtil.checkIntLowerBoundOrThrow(-42, parameterName, 0));
    }

    @Test
    public void checkIntLowerBoundOrThrow_valueArgEqualsBound_returnsValue() {
        final int expectedValue = 0;
        assertThat(InvariantUtil.checkIntLowerBoundOrThrow(expectedValue, parameterName, expectedValue), is(expectedValue));
    }

    @Test
    public void checkIntLowerBoundOrThrow_valueArgIsAboveBound_returnsValue() {
        final int expectedValue = 42;
        assertThat(InvariantUtil.checkIntLowerBoundOrThrow(expectedValue, parameterName, 0), is(expectedValue));
    }
}
