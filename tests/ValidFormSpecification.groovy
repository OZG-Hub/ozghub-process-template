import commons.serviceportal.forms.FormValidator
import spock.lang.Specification

class ValidFormSpecification extends Specification {
  def "Verify form is valid"() {
    when:
    List<String> forms = [
            "testPR-v1.0-de.json",
            "CustomerName_ProcessName_ErrorForm-v1.0-de.json"
    ]
    forms.each { form ->
      new FormValidator(getClass().getResourceAsStream(form).text).validate(true)
    }

    then:
    noExceptionThrown()
  }
}
