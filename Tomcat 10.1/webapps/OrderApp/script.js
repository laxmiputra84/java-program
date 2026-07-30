function validateForm() {

    var name = document.getElementById("name").value;

    if (name == "") {
        alert("Please enter your name!");
        return false;
    }

    return true;
}
