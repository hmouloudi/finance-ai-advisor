package com.sudoworx.finance_ai_advisor.s3;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import tools.jackson.databind.ObjectMapper;

@Service
@Slf4j
public class S3InboundConsumer {
    private final ObjectMapper objectMapper;

    public S3InboundConsumer(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    @KafkaListener(topics = "minio-events", groupId = "finance-ai-advisor-group")
    public void consume(String message) {
        log.info("Received Kafka message from minio-events topic");
        try {
            S3EventMessage s3Event = objectMapper.readValue(message, S3EventMessage.class);

            if (s3Event.getRecords() != null && !s3Event.getRecords().isEmpty()) {
                S3EventMessage.S3Record record = s3Event.getRecords().get(0);
                String bucketName = record.getS3().getBucket().getName();
                String objectKey = record.getS3().getObject().getKey();
                String contentType = record.getS3().getObject().getContentType();
                long fileSize = record.getS3().getObject().getSize();

                log.info("Processing S3 event - EventName: {}, Bucket: {}, Key: {}, ContentType: {}, Size: {} bytes",
                         s3Event.getEventName(), bucketName, objectKey, contentType, fileSize);
                // Validate the event
                if (!isValidS3Event(s3Event)) {
                    log.warn("Invalid or unsupported S3 event. Skipping...");
                    return;
                }
                // Download the file from S3
                String downloadedFilePath = "";
                if (downloadedFilePath != null) {
                    // Process the file and save to pgvector
                    //s3FileService.processAndSaveToPgVector(downloadedFilePath);
                } else {
                    log.error("Failed to download file from S3: {}/{}", bucketName, objectKey);
                }
            } else {
                log.warn("No records found in S3 event message");
            }
        } catch (Exception e) {
            log.error("Error processing S3 message: {}", e.getMessage(), e);
        }
    }

    /**
     * Validates if the S3 event should be processed
     */
    private boolean isValidS3Event(S3EventMessage s3Event) {
        // Only process object creation events
        if (!s3Event.getEventName().contains("ObjectCreated")) {
            log.debug("Skipping non-ObjectCreated event: {}", s3Event.getEventName());
            return false;
        }

        if (s3Event.getRecords().isEmpty()) {
            return false;
        }

        S3EventMessage.S3Record record = s3Event.getRecords().get(0);

        // Validate required fields
        if (record.getS3() == null ||
            record.getS3().getBucket() == null ||
            record.getS3().getObject() == null) {
            return false;
        }

        return true;
    }
}
