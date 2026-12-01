package processIdHere

import de.seitenbau.serviceportal.scripting.api.v1.ScriptingApiV1
import de.seitenbau.serviceportal.scripting.api.v1.fitconnect.FitConnectSubmissionServiceResultV1

import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

ScriptingApiV1 api = apiV1 // Variable is automatically set by Serviceportal process engine

api.setVariable("killable", false)

FitConnectSubmissionServiceResultV1 fitConnectResult = api.getVariable("fitConnectResult", FitConnectSubmissionServiceResultV1)
assert fitConnectResult != null

String submissionId = fitConnectResult.submissionId
String caseId = fitConnectResult.caseId

api.logger.info("Sending data to FIT-Connect succeeded. submissionId = '$submissionId', caseId = '$caseId'")

// The process waits 15 days for FIT-Connect acceptance or rejection callbacks, counted from the submission.
String submissionDeadline = LocalDateTime.now().plusDays(15)
        .format(DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm:ss"))
api.setVariable("fitConnectSubmissionDeadline", submissionDeadline)

// Used for Bund ID account message:
api.setVariable("fitConnectCaseId", caseId)
api.setVariable("fitConnectSubmissionId", submissionId)
