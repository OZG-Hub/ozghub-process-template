package processIdHere

import commons.serviceportal.SupportContactDataGetter
import de.seitenbau.serviceportal.scripting.api.v1.ScriptingApiV1

ScriptingApiV1 api = apiV1 // Variable is automatically set by Serviceportal process engine

String fitConnectRejectMessageText = """\
Guten Tag,

Ihr Antrag auf ein TODO_HIER_PROZESSNAME konnte nicht zugestellt werden.

Bitte wenden Sie sich mit der Support-ID '${api.processInstance.id}' an die folgende Stelle:
${SupportContactDataGetter.getSupportContactOnOzgHub(api)}
""".stripIndent()
api.setVariable("fitConnectRejectMessageText", fitConnectRejectMessageText)
