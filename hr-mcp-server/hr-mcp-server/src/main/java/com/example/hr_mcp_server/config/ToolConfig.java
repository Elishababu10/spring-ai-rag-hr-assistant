package com.example.hr_mcp_server.config;

import com.example.hr_mcp_server.tools.HrTools;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.ai.tool.method.MethodToolCallbackProvider;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ToolConfig {

    @Bean
    public ToolCallbackProvider hrToolProvider(HrTools hrTools) {

        return MethodToolCallbackProvider.builder()
                .toolObjects(hrTools)
                .build();
    }
}