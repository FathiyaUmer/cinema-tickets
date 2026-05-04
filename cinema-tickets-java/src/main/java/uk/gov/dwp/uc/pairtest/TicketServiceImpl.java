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

    Map<TicketTypeRequest.Type, Integer> ticketCounts = 
            aggregateTickets(ticketTypeRequests);
    
    

    validateBusinessRules(ticketCounts);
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

    private void validateBusinessRules(Map<TicketTypeRequest.Type, Integer> counts) {
        int adults = counts.get(TicketTypeRequest.Type.ADULT);
        int children = counts.get(TicketTypeRequest.Type.CHILD);
        int infants = counts.get(TicketTypeRequest.Type.INFANT);

        int total = adults + children + infants;

        if (total > 25) {
            throw new InvalidPurchaseException("Maximum 25 tickets allowed");
        }

        if ((children > 0 || infants > 0) && adults == 0) {
            throw new InvalidPurchaseException("Child/Infant require Adult");
        }  

        if (infants > adults) {
            throw new InvalidPurchaseException("Each infant must have an adult");
        }
    }

    private int calculateAmount(Map<TicketTypeRequest.Type, Integer> counts) {
        int adults = counts.get(TicketTypeRequest.Type.ADULT);
        int children = counts.get(TicketTypeRequest.Type.CHILD);

        return (adults * 25) + (children * 15);
    }

    private int calculateSeats(Map<TicketTypeRequest.Type, Integer> counts) {
        int adults = counts.get(TicketTypeRequest.Type.ADULT);
        int children = counts.get(TicketTypeRequest.Type.CHILD);

        return adults + children;
    }
}