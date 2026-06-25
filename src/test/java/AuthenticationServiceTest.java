import org.easymock.EasyMock;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

/*
* @RunWith(EasyMockRunner.class)
*
* @TestSubject
* AuthenticationService authenticationService = new AuthenticationService;
*
* @Mock
* UserRepository userRepository;
* */


public class AuthenticationServiceTest {

    UserRepository mockUserRepository = EasyMock.createMock(UserRepository.class);

    AuthenticationService authService = new AuthenticationService(mockUserRepository);

    @Test
    public void testAuthenticateUser() {
        //add the behavior
        EasyMock.expect(mockUserRepository.authenticateUser("Patrick Morel", "Pat12345")).andReturn(true);
        EasyMock.expect(mockUserRepository.authenticateUser("Patrick Morel", "WrongPass12345")).andReturn(false);
        //activate the mock
        EasyMock.replay(mockUserRepository);

        //JUnit test
        boolean result1 = authService.authenticate("Patrick Morel", "Pat12345");
        assertTrue(result1);

        //boolean result2 = authService.authenticate("Patrick Morel", "WrongPass12345");
        //assertFalse(result2);

        //verify call to UserRepository was made
        EasyMock.verify(mockUserRepository);
        }

    }
