package processIdHere

import de.seitenbau.serviceportal.scripting.api.v1.ScriptingApiV1
import de.seitenbau.serviceportal.scripting.api.v1.fitconnect.FitConnectSubmissionCallbackV1

ScriptingApiV1 api = apiV1 // Variable is automatically set by Serviceportal process engine

FitConnectSubmissionCallbackV1 callback = api.getVariable("fitConnectSubmissionCallback", FitConnectSubmissionCallbackV1)

String eventType = callback?.eventType
api.logger.info("Received FIT-Connect callback for submission '${callback?.submissionId}' with event type '$eventType'")

// Only a rejection requires a message to the applicant. Accepted submissions are terminated silently.
api.setVariable("isRejected", eventType == "https://schema.fitko.de/fit-connect/events/reject-submission")
