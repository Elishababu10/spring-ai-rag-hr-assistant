package com.example.hr_mcp_server.tools;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class HrTools {
    @Tool(description = "Get leave balance of an employee")
    public String getLeaveBalance(String employeeId) {

        return "Employee " + employeeId +
                " has 8 Casual Leaves and 5 Sick Leaves remaining.";
    }

    @Tool(description = "Apply leave for an employee")
    public String applyLeave(String employeeId,
                             String leaveType,
                             int days) {

        System.out.println("******** APPLY LEAVE TOOL CALLED ********");

        return "Leave applied successfully for Employee "
                + employeeId +
                ". Type: " + leaveType +
                ", Days: " + days;
    }
}