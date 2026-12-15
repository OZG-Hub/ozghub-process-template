package processIdHere

import de.seitenbau.serviceportal.scripting.api.v1.ScriptingApiV1

import java.time.LocalDateTime
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter

ScriptingApiV1 api = apiV1 // Variable is automatically set by Serviceportal process engine

// The process waits 15 days for FIT-Connect acceptance or rejection callbacks, counted from the submission.
String submissionDeadline = ZonedDateTime.now()
        .plusDays(15)
        .format(DateTimeFormatter.ISO_OFFSET_DATE_TIME)
api.setVariable("fitConnectSubmissionDeadline", submissionDeadline)