package hamza.patient.net.clustereddata.mappers;

import hamza.patient.net.clustereddata.dtos.TransactionDTO;
import hamza.patient.net.clustereddata.entities.TransactionEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring",uses = {})
public interface TransactionMapper {
    
    TransactionEntity toEntity(TransactionDTO dto);
    
    TransactionDTO toDTO(TransactionEntity entity);
}
