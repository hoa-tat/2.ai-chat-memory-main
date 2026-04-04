package com.javatechie.tool;

import com.javatechie.entity.SupportTicket;
import com.javatechie.repository.SupportTicketRepository;
import com.javatechie.service.SupportTicketService;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
public class ITSupportTicketTool {

    private final SupportTicketService supportTicketService;

    @Tool(description = "Create a support ticket with description and email")
    public SupportTicket createTicket(
            @ToolParam(description = "Description of the issue") String description,
            @ToolParam(description = "User email") String email) {
        return supportTicketService.createSupportTicket(description, email);
    }

    @Tool(description = "Add comment to a support ticket")
    public String addComment(
            @ToolParam(description = "Ticket ID") Long id,
            @ToolParam(description = "Comment Text") String comment) {
        return supportTicketService.addComment(id, comment);
    }

    @Tool(description = "Escalate a support ticket to high priority")
    public String escalateTicket(
            @ToolParam(description = "Ticket ID") Long id) {
        return supportTicketService.escalateTicket(id);
    }

    @Tool(description = "Get details of a support ticket by ID")
    public SupportTicket getTicketDetails(
            @ToolParam(description = "Ticket ID") Long id) {
        return supportTicketService.getTicketDetail(id);
    }

    @Tool(description = "List all support ticket")
    public List<SupportTicket> listAllTickets() {
        return supportTicketService.getAllTickets();
    }
}
