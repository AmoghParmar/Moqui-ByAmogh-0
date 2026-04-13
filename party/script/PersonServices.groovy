import org.moqui.entity.EntityValue

def createPerson() {
    EntityValue newParty = ec.entity.makeValue("party.Party")
    newParty.set("partyId", partyId)
    newParty.set("partyTypeEnumId", "PERSON")
    newParty.set("createdDate", ec.user.nowTimestamp)
    newParty.create()

    EntityValue newPerson = ec.entity.makeValue("party.Person")
    newPerson.set("partyId", partyId)
    newPerson.set("firstName", firstName)
    newPerson.set("lastName", lastName)
    newPerson.create()
}
