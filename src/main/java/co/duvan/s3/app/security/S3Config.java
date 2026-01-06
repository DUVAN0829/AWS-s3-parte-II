package co.duvan.s3.app.security;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.auth.credentials.AwsBasicCredentials;
import software.amazon.awssdk.auth.credentials.AwsCredentials;
import software.amazon.awssdk.auth.credentials.StaticCredentialsProvider;
import software.amazon.awssdk.regions.Region;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.presigner.S3Presigner;

import java.net.URI;

@Configuration
public class S3Config {

    @Value("${aws.access.key}")
    private String accesKey;

    @Value("${aws.secret.key}")
    private String secretKey;

    @Value("${aws.region}")
    private String region;

    @Bean
    public S3Client getS3Client() {

        AwsCredentials basicCredentials = AwsBasicCredentials.create(accesKey, secretKey);

        return S3Client.builder()
                .region(Region.of(region))
                .credentialsProvider(StaticCredentialsProvider.create(basicCredentials))
                .build();

    }

    /*
     * Objeto para prefirmar URLs
     */
    @Bean
    public S3Presigner getS3Presigner() {
        AwsCredentials basiccredentials = AwsBasicCredentials.create(accesKey, secretKey);
        return S3Presigner.builder()
                .region(Region.of(this.region))
                .credentialsProvider(StaticCredentialsProvider.create(basiccredentials))
                .build();
    }

}
