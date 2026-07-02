package com.mockito;

// MyService depends on ExternalApi to fetch data.
// We inject the dependency through the constructor so it can be mocked in tests.
public class MyService {

    private final ExternalApi externalApi;

    public MyService(ExternalApi externalApi) {
        this.externalApi = externalApi;
    }

    public String fetchData() {
        return externalApi.getData();
    }
}