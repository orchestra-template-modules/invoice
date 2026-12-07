package com.sample


import ir.moke.microfox.api.http.annotation.Path
import ir.moke.orchestra.api.ModuleLogger
import ir.moke.orchestra.api.annotation.Rest

@Rest
@Path("/api")
class InvoiceResources {
    private static final ModuleLogger logger = ModuleLogger.getLogger(InvoiceResources)

    @Path("/invoice")
    static void invoice() {
        logger.info("Invoice service called")
    }
}
