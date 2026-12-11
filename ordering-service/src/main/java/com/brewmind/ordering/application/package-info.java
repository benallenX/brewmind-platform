/**
 * Application layer: use cases (for example PlaceOrder, ReorderUsual,
 * AdvanceOrderStatus) that coordinate domain objects to do one job for a caller.
 *
 * Declares the ports it needs as interfaces (for example OrderRepository,
 * Clock, EventPublisher); adapters implement them.
 * May depend on: domain. Must not depend on: adapters, web or database code.
 */
package com.brewmind.ordering.application;
