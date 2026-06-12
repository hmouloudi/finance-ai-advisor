package com.sudoworx.finance_ai_advisor.s3;

import java.io.InputStream;
import java.util.List;

import org.springframework.ai.document.Document;
import org.springframework.ai.reader.pdf.PagePdfDocumentReader;
import org.springframework.ai.reader.pdf.config.PdfDocumentReaderConfig;
import org.springframework.ai.transformer.splitter.TokenTextSplitter;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.core.io.InputStreamResource;
import org.springframework.core.io.Resource;
import org.springframework.stereotype.Service;

import lombok.extern.slf4j.Slf4j;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;

@Service
@Slf4j
public class S3FileService {

    private final S3Client s3Client;
    private final VectorStore vectorStore;

    public S3FileService(S3Client s3Client, VectorStore vectorStore) {
        this.s3Client = s3Client;
        this.vectorStore = vectorStore;
    }

    public void processAndSavePDFToPgVector(String bucketName, String objectKey) {
        final var request = GetObjectRequest.builder()
            .bucket(bucketName)
            .key(objectKey)
            .build();

        try (InputStream inputStream = s3Client.getObject(request)) {

            Resource resource = new InputStreamResource(inputStream);
            PagePdfDocumentReader pdfReader =
                new PagePdfDocumentReader(
                    resource,
                    PdfDocumentReaderConfig.builder().build()
                );
            log.info("Splitting document's text");
            List<Document> documents = pdfReader.get();

            List<Document> documentSplits = TokenTextSplitter.builder().build()
                .split(documents);

            log.info("Creating and storing Embeddings from Documents");
            vectorStore.add(documentSplits);

            log.info("Successfully indexed {}", objectKey);
        } catch (Exception e) {
            log.error("Failed to process PDF {}", objectKey, e);
        }
    }
}
