package com.sudoworx.finance_ai_advisor.s3;

import com.fasterxml.jackson.annotation.JsonProperty;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
public class S3EventMessage {

    @JsonProperty("EventName")
    private String eventName;

    @JsonProperty("Key")
    private String key;

    @JsonProperty("Records")
    private List<S3Record> records;

    @Data
    @NoArgsConstructor
    public static class S3Record {
        private String eventVersion;
        private String eventSource;
        private String awsRegion;
        private String eventTime;
        private String eventName;
        private UserIdentity userIdentity;
        private RequestParameters requestParameters;
        private ResponseElements responseElements;
        private S3Details s3;
        private Source source;
    }

    @Data
    @NoArgsConstructor
    public static class UserIdentity {
        private String principalId;
    }

    @Data
    @NoArgsConstructor
    public static class RequestParameters {
        private String principalId;
        private String region;
        private String sourceIPAddress;
    }

    @Data
    @NoArgsConstructor
    public static class ResponseElements {
        @JsonProperty("x-amz-id-2")
        private String amzId2;

        @JsonProperty("x-amz-request-id")
        private String amzRequestId;

        @JsonProperty("x-minio-deployment-id")
        private String minioDeploymentId;

        @JsonProperty("x-minio-origin-endpoint")
        private String minioOriginEndpoint;
    }

    @Data
    @NoArgsConstructor
    public static class S3Details {
        private String s3SchemaVersion;
        private String configurationId;
        private Bucket bucket;
        private S3Object object;
    }

    @Data
    @NoArgsConstructor
    public static class Bucket {
        private String name;
        private OwnerIdentity ownerIdentity;
        private String arn;
    }

    @Data
    @NoArgsConstructor
    public static class OwnerIdentity {
        private String principalId;
    }

    @Data
    @NoArgsConstructor
    public static class S3Object {
        private String key;
        private long size;
        private String eTag;
        private String contentType;
        private UserMetadata userMetadata;
        private String sequencer;
    }

    @Data
    @NoArgsConstructor
    public static class UserMetadata {
        @JsonProperty("content-type")
        private String contentType;
    }

    @Data
    @NoArgsConstructor
    public static class Source {
        private String host;
        private String port;
        private String userAgent;
    }
}