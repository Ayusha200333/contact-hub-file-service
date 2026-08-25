package lk.ijse.file_service;

import org.springframework.data.mongodb.repository.MongoRepository;

public interface FileRepository extends MongoRepository<FileMetaData, String> {
}