package com.studentsocialanalyser.service;

import com.studentsocialanalyser.enums.RiskLevel;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class EngagementServiceTest {

    @Test
    void deriveRisk_shouldReturnHighRiskForScoreBelow50() {
        EngagementService service = new EngagementService(null, null, null, null);
        assertEquals(RiskLevel.HIGH_RISK, service.deriveRisk(49));
    }

    @Test
    void deriveRisk_shouldReturnMediumRiskForScoreBetween50And80() {
        EngagementService service = new EngagementService(null, null, null, null);
        assertEquals(RiskLevel.MEDIUM_RISK, service.deriveRisk(50));
        assertEquals(RiskLevel.MEDIUM_RISK, service.deriveRisk(80));
    }

    @Test
    void deriveRisk_shouldReturnLowRiskForScoreAbove80() {
        EngagementService service = new EngagementService(null, null, null, null);
        assertEquals(RiskLevel.LOW_RISK, service.deriveRisk(81));
    }
}
