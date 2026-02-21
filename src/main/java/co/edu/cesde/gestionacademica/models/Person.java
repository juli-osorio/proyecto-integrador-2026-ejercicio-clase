package co.edu.cesde.gestionacademica.models;

public class Person {

    Long userId;
    String code;
    String documentNumber;
    String firstName;
    String lastName;
    Boolean status;

    public String getCode() {
        return code;
    }

    public Long getUserId() {
        return userId;
    }

    public String getDocumentNumber() {
        return documentNumber;
    }

    public String getFirstName() {
        return firstName;
    }

    public Boolean getStatus() {
        return status;
    }

    public String getLastName() {
        return lastName;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public void setDocumentNumber(String documentNumber) {
        this.documentNumber = documentNumber;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

}
