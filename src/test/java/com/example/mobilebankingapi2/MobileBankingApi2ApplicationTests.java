package com.example.mobilebankingapi2;

import com.example.mobilebankingapi2.domain.CustomerSegment;
import com.example.mobilebankingapi2.repository.CustomerSegmentRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MobileBankingApi2ApplicationTests {

    @Autowired
    private CustomerSegmentRepository customerSegmentRepository;

    @Test
    public void testFindCustomerSegment() {
        customerSegmentRepository.findAll()
                .forEach(customerSegment -> System.out.println(customerSegment.getCustomers()));
    }

}
