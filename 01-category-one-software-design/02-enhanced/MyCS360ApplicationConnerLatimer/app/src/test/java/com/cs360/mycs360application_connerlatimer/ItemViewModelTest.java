package com.cs360.mycs360application_connerlatimer;

import static org.junit.Assert.assertEquals;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestRule; // Explicitly required for the JUnit @Rule type validation
import org.mockito.Mockito;
import android.app.Application;

import androidx.arch.core.executor.testing.InstantTaskExecutorRule;
import com.cs360.mycs360application_connerlatimer.viewmodel.ItemViewModel;

public class ItemViewModelTest {

    // Explicitly defines the field as a baseline generic TestRule interface wrapper
    @Rule
    public TestRule instantExecutorRule = new InstantTaskExecutorRule();

    private ItemViewModel itemViewModel;
    private Application mockApplication;

    @Before
    public void setUp() {
        mockApplication = Mockito.mock(Application.class);
        // Isolate architecture and pass mocked environment reference context
        itemViewModel = new ItemViewModel(mockApplication);
    }

    @Test
    public void verifyBlankItemRejected() {
        // Fire empty item name data stream mutation parameters
        itemViewModel.addNewItem("testUser", "", "10-31-2026", "5");

        // Assert that form validation guards accurately catch and intercept bad strings
        assertEquals("Error: Inventory item name cannot be blank.", itemViewModel.toastNotification.getValue());
    }

    @Test
    public void verifyNegativeQuantityCaught() {
        // Fire illegal mathematical volume metrics to input handler
        itemViewModel.addNewItem("testUser", "Wrench", "10-31-2026", "-12");

        // Assert that the boundary error is trapped immediately by the viewmodel exception filters
        assertEquals("Error: Stock volume levels cannot be negative.", itemViewModel.toastNotification.getValue());
    }
}
