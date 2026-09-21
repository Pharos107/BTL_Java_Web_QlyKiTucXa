package com.ktx.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ktx.domain.MaintenanceTicket;

import com.ktx.domain.enums.TicketStatus;

public interface MaintenanceTicketRepository extends JpaRepository<MaintenanceTicket, Long> {
    long countByStatus(TicketStatus status);
    long countByStatusAndRoomBuildingId(TicketStatus status, Long buildingId);
}
