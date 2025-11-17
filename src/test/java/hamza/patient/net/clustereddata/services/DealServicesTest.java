package hamza.patient.net.clustereddata.services;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;

@SpringBootTest
@AutoConfigureTestDatabase
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class DealServicesTest {
//
//    @Autowired
//    private DealServices dealServices;
//
//    @Autowired
//    private DealRepository dealRepository;
//
//    @Test
//    void importCsv_insertsAndSkipsDuplicatesAndInvalidRows() throws IOException {
//        String csv = String.join("\n",
//                "Deal Unique Id,From Currency ISO Code,To Currency ISO Code,Deal timestamp,Deal Amount in ordering currency",
//                "D001,USD,EUR,2025-01-01T10:15:30,1000.50",
//                "D002,EUR,USD,2025-01-02 12:00:00,2500",
//                "D002,EUR,USD,2025-01-02 12:00:00,2500", // duplicate by unique id
//                "BAD1,US,EU,2025-01-02 12:00:00,2500", // invalid ISO codes
//                "BAD2,GBP,JPY,not-a-date,10" // invalid timestamp
//        );
//        try (BufferedReader reader = new BufferedReader(new StringReader(csv))) {
//            ImportSummary summary = dealServices.importCsv(reader);
//            Assertions.assertEquals(5, summary.getTotalRows());
//            Assertions.assertEquals(2, summary.getInserted());
//            Assertions.assertEquals(1, summary.getSkippedDuplicate());
//            Assertions.assertEquals(2, summary.getInvalid());
//            // Repository should have only two rows
//            List<Deal> all = dealRepository.findAll();
//            Assertions.assertEquals(2, all.size());
//        }
//    }
}
