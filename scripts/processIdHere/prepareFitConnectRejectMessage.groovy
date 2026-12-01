package processIdHere

import commons.serviceportal.SupportContactDataGetter
import de.seitenbau.serviceportal.scripting.api.v1.ScriptingApiV1

ScriptingApiV1 api = apiV1 // Variable is automatically set by Serviceportal process engine

String fitConnectRejectMessageText = "Guten Tag, \n\nIhr Antrag auf ein TODO_HIER_PROZESSNAME konnte nicht zugestellt werden." +
        "\n\nBitte wenden Sie sich mit der Support-ID '${api.processInstance.id}' an die folgende Stelle:" +
        "\n\n${SupportContactDataGetter.getSupportContactOnOzgHub(api)}"
api.setVariable("fitConnectRejectMessageText", fitConnectRejectMessageText)
