package testPR

import de.seitenbau.serviceportal.scripting.api.v1.ScriptingApiV1
import de.seitenbau.serviceportal.scripting.api.v1.form.content.BinaryContentV1
import de.seitenbau.serviceportal.scripting.api.v1.form.content.FormContentV1

ScriptingApiV1 api = apiV1 // Variable is automatically set by Serviceportal process engine
FormContentV1 applicantForm = api.getVariable("applicantForm", FormContentV1)

// set FIT-Connect payload
String fitConnectPayload = '<test>true</test>'
api.setVariable("fitConnectPayload", fitConnectPayload)

// set attachments for FIT-Connect
// TODO: By default, this code collects all the files a user uploaded with the multi-upload form field type.
//   If this is not what is required, feel free to modify this code
Set<BinaryContentV1> fitConnectAttachments = [] // start with an empty set
applicantForm.fields.findAll { it.value.value instanceof List }.each {
  // Field could be a multi-upload, but could also be a normal list element. So we need to look at the actual values
  List list = it.value.value as List
  list.each { element ->
    if (element instanceof BinaryContentV1) {
      // Now we know, that this is indeed a multi-upload
      fitConnectAttachments.add(element)
    }
  }
}
api.setVariable("fitConnectAttachments", fitConnectAttachments)
