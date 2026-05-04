package uk.gov.dwp.uc.pairtest;

import uk.gov.dwp.uc.pairtest.domain.TicketTypeRequest;
import uk.gov.dwp.uc.pairtest.exception.InvalidPurchaseException;

public class TicketServiceImpl implements TicketService {
    /**
     * Should only have private methods other than the one below.
     */

    @Override
    public void purchaseTickets(Long accountId, TicketTypeRequest... ticketTypeRequests) throws InvalidPurchaseException {
        if (accountId == null || accountId <= 0) {
            throw new InvalidPurchaseException("Invalid account id");
        }

        if (ticketTypeRequests == null || ticketTypeRequests.length == 0) {
            throw new InvalidPurchaseException("No ticket requests provided");
        }

    private Map<TicketTypeRequest.Type, Integer> aggregateTickets(TicketTypeRequest... requests) {
        Map<TicketTypeRequest.Type, Integer> counts = 
                new EnumMap<>(TicketTypeRequest.Type.class);

        for (TicketTypeRequest.Type type : TicketTypeRequest.Type.values()) {
            counts.put(type, 0);
        }

        for (TicketTypeRequest request : requests) {
            if (request == null || request.getNoOfTickets() <= 0) {
                throw new InvalidPurchaseException("Invalid ticket request");
            }

            counts.merge(request.getTicketType(),
                    request.getNoOfTickets(),
                    Integer::sum);
        }

        return counts;

    }

    Map<TicketTypeRequest.Type, Integer> ticketCounts = 
            aggregateTickets(ticketTypeRequests);

}
}