# Scaling Microservices with Virtual Threads and Spring Boot

## Atlanta Developer Conference 2025

This project was created for the **Atlanta Developer Conference 2025** (https://www.atldevcon.com/) presentation titled **"Scaling Microservices with Virtual Threads and Spring Boot"**.

## Talk Summary

This presentation explores how Java's Virtual Threads (Project Loom) revolutionize Spring Boot microservices development by enabling massive concurrency with minimal resource overhead. Learn how to leverage virtual threads to build highly scalable applications that can handle thousands of concurrent requests while maintaining simplicity and performance.

Key topics covered:
- Introduction to Java Virtual Threads and Project Loom
- Configuring Spring Boot 3.x for virtual thread support
- Performance comparisons: traditional threads vs virtual threads
- Best practices for building concurrent microservices
- Real-world scenarios and optimization techniques
- Handling external API calls efficiently with virtual threads

## About This Repository

This Spring Boot application demonstrates the practical implementation of virtual threads in a microservices architecture. The project showcases:

### Core Features
- **Virtual Thread Integration**: Configured Spring Boot 3.5.6 with Java 25 to use virtual threads (`spring.threads.virtual.enabled: true`)
- **RESTful API**: Complete CRUD operations for Posts and Comments
- **External API Integration**: Fetches data from JSONPlaceholder API using optimized HTTP client configuration
- **Database Operations**: H2 in-memory database with JPA/Hibernate integration
- **Concurrent Processing**: Demonstrates handling multiple external API calls efficiently

### Technical Highlights
- **HTTP Client Optimization**: Custom `RestClient` configuration using HTTP/1.1 to avoid concurrent streams issues
- **Virtual Thread Executor**: Uses `Executors.newVirtualThreadPerTaskExecutor()` for HTTP operations
- **Thread Safety**: Implements safe concurrent data operations
- **Performance Configuration**: Tomcat thread pool limited to 10 threads while leveraging virtual threads for scalability


### Key Components
- **Data Fetching Service**: `JsonPlaceholderDataService` for external API integration
- **HTTP Configuration**: Optimized for virtual thread usage and concurrent requests
- **Entity Management**: Post and Comment entities with proper relationships
- **Service Layer**: Business logic with thread-safe operations

## Getting Started

### Prerequisites
- Java 21+ (configured for Java 25)
- Maven 3.6+

### Running the Application
```bash
# Clone the repository
git clone <repository-url>
cd atldevconf-2025-virtual-thread

# Run the application
./mvnw spring-boot:run
```

### Accessing the Application
- Main Application: http://localhost:8080
- H2 Database Console: http://localhost:8080/h2-console
  - JDBC URL: `jdbc:h2:file:./data/devdb`
  - Username: `sa`
  - Password: (empty)

### Testing Virtual Threads
The application automatically uses virtual threads for:
- HTTP requests to external APIs
- Web request processing
- Database operations

Monitor thread usage and performance by observing the application logs and H2 console.

## Configuration Highlights

### Virtual Threads Configuration
```yaml
spring:
  threads:
    virtual:
      enabled: true
server:
  tomcat:
    threads:
      max: 10  # Low platform thread count, high virtual thread usage
```

### HTTP Client Configuration
The project includes optimized HTTP client setup to prevent "too many concurrent streams" errors when using virtual threads with external APIs.

---

## Thank You! 🙏

Thank you for checking out this repository! This project demonstrates the power and simplicity of integrating virtual threads into Spring Boot applications for building highly concurrent and scalable microservices.

If you attended the Atlanta Developer Conference 2025 session or found this repository helpful, I'd love to hear your feedback and see how you implement virtual threads in your own projects.

**Happy coding with Virtual Threads!** 🚀

---

### Additional Resources
- [Spring Boot Virtual Threads Documentation](https://docs.spring.io/spring-boot/docs/current/reference/html/features.html#features.spring-application.virtual-threads)
- [Java Virtual Threads (JEP 444)](https://openjdk.org/jeps/444)
- [Atlanta Developer Conference](https://www.atldevcon.com/)

### License
This project is created for educational purposes as part of the Atlanta Developer Conference 2025 presentation.