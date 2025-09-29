package roychan.gill.java.time;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import roychan.gill.java.time.repo.TimeRepository;
import roychan.gill.java.time.repo.impl.TimeRepositoryImpl;

public class RepoTest {

    public  static TimeRepository timeRepository;

    @BeforeEach
    void setUp() {
        timeRepository = new TimeRepositoryImpl();
    }

    @Test
    void testRepo() {

        timeRepository.create();

    }
}
