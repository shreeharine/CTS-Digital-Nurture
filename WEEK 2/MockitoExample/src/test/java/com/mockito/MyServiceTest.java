package com.mockito;

import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

public class MyServiceTest {

    @Test
    public void testExternalApi() {
        // Arrange: Create a mock object for ExternalApi
        ExternalApi mockApi = Mockito.mock(ExternalApi.class);

        // Stub: Tell the mock what to return when getData() is called
        when(mockApi.getData()).thenReturn("Mock Data");

        // Act: Pass the mock into MyService and call fetchData()
        MyService service = new MyService(mockApi);
        String result = service.fetchData();

        // Assert: Verify the result matches the stubbed value
        assertEquals("Mock Data", result);
        System.out.println("testExternalApi passed: result = " + result);

        // Verify: Confirm that getData() was actually called once
        verify(mockApi, times(1)).getData();
        System.out.println("verify passed: getData() was called exactly once");
    }
}