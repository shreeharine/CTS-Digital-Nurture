package com.mockito;

import static org.mockito.Mockito.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class MyServiceTest {

    @Test
    public void testVerifyInteraction() {
        // Arrange: Create a mock object for ExternalApi
        ExternalApi mockApi = Mockito.mock(ExternalApi.class);

        // Act: Create service with mock and call fetchData()
        MyService service = new MyService(mockApi);
        service.fetchData();

        // Verify: Confirm that getData() was called exactly once
        verify(mockApi).getData();
        System.out.println("verify passed: getData() was called on the mock");
    }
}