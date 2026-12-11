/**
 * Outbound Postgres adapter: implements the application's repository ports
 * with hand-written SQL (Spring JdbcClient) and maps rows to and from domain
 * objects. The only place that knows table and column names.
 *
 * May depend on: application ports and domain. Nothing in domain or
 * application may depend on this package.
 */
package com.brewmind.ordering.adapters.out.postgres;
