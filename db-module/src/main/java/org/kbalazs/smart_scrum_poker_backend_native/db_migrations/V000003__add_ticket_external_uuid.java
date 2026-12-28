package org.kbalazs.smart_scrum_poker_backend_native.db_migrations;

import org.flywaydb.core.api.migration.Context;
import org.jooq.DSLContext;

import static org.jooq.impl.SQLDataType.*;

public class V000003__add_ticket_external_uuid extends AbstractBaseJooqMigration
{
    @Override
    public void migrate(Context context)
    {
        DSLContext dslContext = getDslContext(context);

        // opaque external ticket reference (the board_services ticket uuid) - the backend
        // stores and forwards it but never interprets it; null for manually added tickets
        dslContext.alterTable("ticket")
            .addColumn("external_uuid", UUID.nullable(true))
            .execute();
    }
}
