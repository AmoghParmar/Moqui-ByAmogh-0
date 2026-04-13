import org.moqui.context.ExecutionContext
ExecutionContext ec = context.ec

ec.logger.info("DEBUG: Loaded Components: ${ec.factory.componentNames}")
ec.logger.info("DEBUG: Party Component Info: ${ec.factory.getComponentInfo('party')}")
