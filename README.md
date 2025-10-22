# AI-Powered CV and Project Evaluator

This backend service automates the initial screening of job applications by evaluating CVs and project reports using AI/LLM technology.

## Features

- PDF document upload and storage
- Asynchronous AI evaluation pipeline
- RAG (Retrieval Augmented Generation) for context-aware evaluation
- Resilient error handling with retries
- RESTful API endpoints

## Tech Stack

- Java 21
- Spring Boot 3.1.5
- H2 Database
- OpenAI GPT-4
- Apache PDFBox
- Vector DB (for RAG implementation)

## API Endpoints

### 1. Upload Documents
```http
POST /api/upload
Content-Type: multipart/form-data

file: <PDF_FILE>
type: "CV" | "PROJECT_REPORT"

Response:
{
    "id": 1,
    "fileName": "candidate_cv.pdf",
    "type": "CV"
}
```

### 2. Start Evaluation
```http
POST /api/evaluate
Content-Type: application/json

{
    "jobTitle": "Backend Developer",
    "cvId": 1,
    "projectReportId": 2
}

Response:
{
    "id": 456,
    "status": "QUEUED"
}
```

### 3. Get Results
```http
GET /api/result/{id}

Response:
{
    "id": 456,
    "status": "COMPLETED",
    "cvMatchRate": 0.82,
    "cvFeedback": "Strong in backend and cloud...",
    "projectScore": 4.5,
    "projectFeedback": "Meets requirements...",
    "overallSummary": "Good candidate fit..."
}
```

## Setup Instructions

1. Clone the repository
2. Configure application.properties:
   - Set OpenAI API key
   - Configure upload directory
   - Adjust database settings if needed

3. Build the project:
```bash
mvn clean install
```

4. Run the application:
```bash
mvn spring-boot:run
```

## Architecture Design

### Component Overview
- DocumentService: Handles file uploads and storage
- EvaluationService: Manages evaluation jobs and orchestrates the process
- AIService: Interfaces with OpenAI API and implements RAG
- Controllers: RESTful API endpoints
- Async Processing: Non-blocking evaluation pipeline

### Error Handling
- Retry mechanism for AI API calls
- Graceful failure handling
- Status tracking for long-running processes

### Data Flow
1. Document Upload → Storage → Document ID
2. Evaluation Request → Async Processing
3. RAG Context Retrieval → LLM Evaluation
4. Result Aggregation → Final Response

## Security Considerations
- File upload size limits
- API rate limiting
- Input validation
- Secure storage of API keys

## Future Improvements
- Authentication/Authorization
- Advanced error recovery
- Caching layer
- Monitoring and analytics
- Docker containerization
- Cloud deployment support

## Contributing
Please read CONTRIBUTING.md for details on our code of conduct and the process for submitting pull requests.
