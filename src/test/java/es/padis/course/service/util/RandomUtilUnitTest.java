package es.padis.course.service.util;

import org.junit.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class RandomUtilUnitTest {

    @Test
    public void generatePasswordShouldReturnAlphanumericValue() {
        String password = RandomUtil.generatePassword();

        assertThat(password).hasSize(20);
        assertThat(password).matches("[A-Za-z0-9]+");
    }

    @Test
    public void generateActivationKeyShouldReturnNumericValue() {
        String activationKey = RandomUtil.generateActivationKey();

        assertThat(activationKey).hasSize(20);
        assertThat(activationKey).matches("[0-9]+");
    }

    @Test
    public void generateResetKeyShouldReturnNumericValue() {
        String resetKey = RandomUtil.generateResetKey();

        assertThat(resetKey).hasSize(20);
        assertThat(resetKey).matches("[0-9]+");
    }
}
