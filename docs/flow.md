1.Flow of Architecture

Step 1: Payment Request
Client hits Payment API
Payment event created


Step 2: Kafka Publish
Sent to payment-events topic


Step 3: Fraud Service
Consumes event:
payment-events → fraud-service
Checks:
basic mock logic added to check for fraud
Produces:
fraud-checked-events


Step 4: Payment Service
Consumes:
fraud-checked-events
If NOT fraud:
Save to PostgreSQL
If fraud:
Reject OR mark flagged



2. Data Flow vs Storage
Kafka (Ephemeral / Streaming)
- payment-events
- fraud-checked-events
Used for:
communication between services
async processing

PostgreSQL (Persistent)
- payments table
- user_stats table
Used for:
historical data
analytics
fraud baselines


3. Why Kafka?
- Decouples services
- Enables scalability
- Supports retry & fault tolerance
- Handles high throughput


4. Why PostgreSQL?
- Strong consistency
- ACID guarantees
- Suitable for financial data


5. Failure Handling
- Kafka retries
- Idempotent producers
- Consumer offset handling
- Future: DLQ (Dead Letter Queue)


6. Design Decisions
- Used event-driven architecture for loose coupling
- Docker for reproducibility
