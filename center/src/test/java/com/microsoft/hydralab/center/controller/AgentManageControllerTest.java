// Copyright (c) Microsoft Corporation.
// Licensed under the MIT License.

package com.microsoft.hydralab.center.controller;

import com.alibaba.fastjson.JSONObject;
import com.microsoft.hydralab.common.entity.agent.Result;
import com.microsoft.hydralab.common.util.AttachmentService;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AgentManageControllerTest {
    @Test
    void centerInfoReportsGrafanaEnabled() {
        assertTrue(getCenterInfo(true).getBooleanValue("grafanaEnabled"));
    }

    @Test
    void centerInfoReportsGrafanaDisabled() {
        assertFalse(getCenterInfo(false).getBooleanValue("grafanaEnabled"));
    }

    private JSONObject getCenterInfo(boolean grafanaEnabled) {
        AgentManageController controller = new AgentManageController();
        ReflectionTestUtils.setField(controller, "versionName", "1.0.0");
        ReflectionTestUtils.setField(controller, "versionCode", "1");
        ReflectionTestUtils.setField(controller, "grafanaEnabled", grafanaEnabled);
        AttachmentService attachmentService = mock(AttachmentService.class);
        when(attachmentService.getLatestAgentPackage()).thenReturn(null);
        ReflectionTestUtils.setField(controller, "attachmentService", attachmentService);

        Result result = controller.getCenterInfo();
        return (JSONObject) result.getContent();
    }
}
