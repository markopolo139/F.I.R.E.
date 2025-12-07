package mskswwmz.f_i_r_e.businness.services;

import lombok.AccessLevel;
import lombok.experimental.FieldDefaults;
import mskswwmz.f_i_r_e.businness.value.ClassificationResult;
import mskswwmz.f_i_r_e.businness.value.IncidentLocationCategory;
import mskswwmz.f_i_r_e.businness.value.VehicleType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertIterableEquals;

@FieldDefaults(level = AccessLevel.PRIVATE)
@ExtendWith(MockitoExtension.class)
public class ReportClassificationToVehicleTypesMapperTest {
    ReportClassificationToVehicleTypesMapper reportClassificationToVehicleTypesMapper;

    @BeforeEach
    void setUp() {
        reportClassificationToVehicleTypesMapper = new ReportClassificationToVehicleTypesMapper();
    }

    @Test
    void testMapReportClassificationToVehicleTypes_ShouldMapAccordingly() {
        ClassificationResult classificationResult = new ClassificationResult(
                true,
                false,
                null,
                null,
                IncidentLocationCategory.A
        );

        List<VehicleType> expected = new ArrayList<>();
        expected.add(VehicleType.GBA);
        expected.add(VehicleType.GCBA);

        List<VehicleType> result = reportClassificationToVehicleTypesMapper.mapReportClassificationToVehicleTypes(classificationResult);

        assertIterableEquals(expected, result);
    }
}
