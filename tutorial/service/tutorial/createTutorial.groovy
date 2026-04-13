if (!context.description) {
    ec.message.addError("Description is required!")
    return
}
if (context.description.size() < 3) {
    ec.message.addError("Too short bro!")
    return
}

if (context.description?.contains("bad")) {
    ec.message.addError("Invalid word used!")
    return
}

def tutorial = ec.entity.makeValue("tutorial.Tutorial")
tutorial.setFields(context, true, null, null)

if (!tutorial.tutorialId) {
    tutorial.setSequencedIdPrimary()
}

tutorial.create()