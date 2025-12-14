function getStudent(id) {
if (document.getElementById("student"+id).innerHTML=="") {
	fetch('http://localhost:8080/getStudent/' + id) // use HomeController to fetch from our service
	.then(student => student.json()) // JSONify the data returned
	.then(function(student) { // with the JSON data
	// modify textToDisplay below here!
	// finally, change our relevant div to display the var
	document.getElementById("student"+id).innerHTML=textToDisplay;
	});

	var textToDisplay=""; // create and append to a blank var
	// textToDisplay + = "ID: " + student.id + "<br>";
	textToDisplay += "Grade: " + student.grade + "<br>";
	textToDisplay += "Letter Grade: " + student.letterGrade + "<br>";
	textToDisplay += "Attended: " + student.attended + "<br>";
	textToDisplay += "Participated: " + student.participated + "<br>";

} else {
	document.getElementById("student"+id).innerHTML="";
}
}
