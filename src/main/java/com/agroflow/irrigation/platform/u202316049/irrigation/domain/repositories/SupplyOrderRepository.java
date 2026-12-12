package com.agroflow.irrigation.platform.u202316049.irrigation.domain.repositories;

import com.agroflow.irrigation.platform.u202316049.irrigation.domain.model.aggregates.SupplyOrder;

/**
 * Domain-facing persistence contract for supply orders.
 *
 * @author Jefferson Morales
 */
public interface SupplyOrderRepository {
    SupplyOrder save(SupplyOrder order);
}
