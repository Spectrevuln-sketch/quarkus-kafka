// package com.quarkus;

// import io.quarkus.test.junit.QuarkusTest;
// import jakarta.inject.Inject;
// import org.junit.jupiter.api.Test;
// import org.kie.kogito.process.Process;
// import org.kie.kogito.process.ProcessInstance;
// import static org.junit.jupiter.api.Assertions.*;

// @QuarkusTest
// public class CheckoutProcessTest {

//     @Inject
//     Process<CheckoutModel> checkoutProcess; // correct type

//     @Test
//     public void testHappyPath() {

//         CheckoutModel model = checkoutProcess.createModel();

//         model.fromMap(
//             java.util.Map.of(
//                 "orderId", "ORD-1",
//                 "customerId", "C1",
//                 "amount", 100000
//             )
//         );

//         // 3. Create instance
//         ProcessInstance<CheckoutModel> pi = checkoutProcess.createInstance(model);

//         // 4. Start process
//         pi.start();

//         // 5. Assert result
//         assertEquals(ProcessInstance.STATE_COMPLETED, pi.status());
//     }
// }
