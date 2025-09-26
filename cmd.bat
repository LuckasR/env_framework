javac -cp "WebContent\WEB-INF\lib\jakarta.servlet-api-6.0.0.jar" -d build src\com\banque\HelloServlet.java

jar cf MonServlet.jar -C build . 