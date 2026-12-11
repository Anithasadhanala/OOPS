package org.jarwar.Basics.StructuralPatterns;

public class Decorator {
    public static void main(String[] args) {
        HttpClient basicClient = new BasicHttpClient();
        basicClient= new LoggingHttpClientDecorator(basicClient);
        basicClient = new RetryHttpClientDecorator(basicClient, 3);    
        basicClient.sendRequest("http://example.com");
        
    }


    // normal interface that only wants to send hte request.
    interface HttpClient {
        void sendRequest(String url);
    }


    // Basic implementation of the HttpClient interface that sends a request to a given URL.
    // if no more features this is the primary class that is used to send the request, but if we want to add more features then we can use decorator pattern to add more features to this class without modifying this class.
    public static class BasicHttpClient implements HttpClient {
        @Override
        public void sendRequest(String url) {
            System.out.println("Sending request to: " + url);
        }
    }

    // step 1: Create an abstract decorator class that implements the same interface as the component it decorates. This class will hold a reference to an instance of the component and delegate the method calls to it.
    // ***********this abstract class is because each other features/ decorators will extend this class and implement their own features, so we can have multiple decorators that can be combined together to add multiple features to the basic client.
    public static abstract class HttpClientDecorator implements HttpClient {

        // this is the reference to the component that is being decorated, so that we can call the methods of the component from the decorator class.
        protected HttpClient decoratedClient;

        public HttpClientDecorator(HttpClient decoratedClient) {
            this.decoratedClient = decoratedClient;
        }
    }

    // exmaple for one of the decorator class that adds retry functionality to the basic client. This class extends the abstract decorator class and implements its own sendRequest method that adds retry logic before delegating the call to the decorated client.
    // ***********this class is because each other features/ decorators will extend this class and implement
    public static class RetryHttpClientDecorator extends HttpClientDecorator {

        public RetryHttpClientDecorator(HttpClient decoratedClient, int maxRetries) {
            super(decoratedClient);
        }

        @Override
        public void sendRequest(String url) {
            int maxRetries = 3; // You can set this to any number of retries you want
            System.out.println("Failed to send request after " + maxRetries + " attempts.");

            //  *************** here the program is like this  retry(loggin(basicClient.sendRequest(url))) 
            //  so the order of execution is like this, first the innermost method is called and then the outer methods are called in the order they are wrapped. so first the basicClient.sendRequest(url) is called and then the logging decorator is called and then the retry decorator is called.
            // if i dont write this then inner function would not exceute only retry method is excuted.
            decoratedClient.sendRequest(url);
        }
    }


    public static class LoggingHttpClientDecorator extends HttpClientDecorator {

        public LoggingHttpClientDecorator(HttpClient decoratedClient) {
            super(decoratedClient);
        }

        @Override
        public void sendRequest(String url) {
            System.out.println("Logging request to: " + url);

            // *********** here i wrote this because i wanted to exxcute the basic client.sendRequest(url) method after logging the request, so that the request is sent after logging it. if i dont write this then only logging method is executed and the request is not sent.
            // *********** this is the main point of decorator pattern, that we can add new features to an existing class without modifying it, by wrapping it in a decorator class that adds the new features and delegates the calls to the original class.
            decoratedClient.sendRequest(url);
        }
    }

}
