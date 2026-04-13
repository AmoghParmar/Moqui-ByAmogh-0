import org.moqui.context.ExecutionContext
ExecutionContext ec = context.ec

def partyCount = ec.entity.find("party.Party").count()
def personCount = ec.entity.find("party.Person").count()
def detailCount = ec.entity.find("party.PartyDetail").count()

ec.logger.info("DEBUG: Party count: ${partyCount}")
ec.logger.info("DEBUG: Person count: ${personCount}")
ec.logger.info("DEBUG: PartyDetail count: ${detailCount}")

def parties = ec.entity.find("party.PartyDetail").list()
ec.logger.info("DEBUG: PartyDetail list: ${parties}")
