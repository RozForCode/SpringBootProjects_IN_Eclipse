/**
 * 
 */
function getBook(id) {
	if (document.getElementById("book"+id).innerHTML=="") {
		fetch('http://localhost:8080/getProduct/' + id) 
		.then(book => book.json()) // JSONify the data returned
		.then(function(book) { 
			var textToDisplay="";
			// textToDisplay + = "ID: " + book.id + "<br>";
			// textToDisplay += "Title: " + book.title + "<br>";
			textToDisplay += "Description: " + book.description + "<br>";
			textToDisplay += "Price: " + book.price + "<br>";
			document.getElementById("book"+id).innerHTML=textToDisplay;
		})
	} else {
		document.getElementById("book"+id).innerHTML="";
	}
}



// form
function submitForm() {
		const formData = {
		        id: document.getElementById('id').value,
		        name: document.getElementById('name').value,
		        description: document.getElementById('description').value,
		        price: parseInt(document.getElementById('price').value)
		    };

	    const method = formData.id ? 'PUT' : 'POST'; 

	    fetch(`/api/v1/CoffeeProducts${formData.id ? `/${formData.id}` : ''}`, { 
	        method: method,
	        headers: {
	            'Content-Type': 'application/json'
	        },
	        body: JSON.stringify(formData)
	    })
	    .then(response => {
	        if (!response.ok) {
	            throw new Error('Network response was not ok');
	        }
	        return response.json(); 
	    })
	    .then(data => {
	        console.log('Success:', data);
	        window.location.reload();
	    })
	    .catch(error => {
	        console.error('Error:', error);
	    });
	}
		// delete
		function deleteBook(id) {
		            fetch(`/api/v1/CoffeeProducts/${id}`, {
		                method: 'DELETE'
		            })
		            .then(response => {
		                if (!response.ok) {
		                    throw new Error('Network response was not ok');
		                }
		                console.log(`Book with ID ${id} deleted`);
		                window.location.reload();
		            })
		            .catch(error => {
		                console.error('Error:', error);
		            });
		        }
		// update
		        function updateBook(id) {
		            // Fetch the book data to populate the form
		            fetch(`/api/v1/CoffeeProducts/${id}`)
		            .then(response => {
		                if (!response.ok) {
		                    throw new Error('Network response was not ok');
		                }
		                return response.json();
		            })
		            .then(book => {
		                // Populate the form with book data
		                document.getElementById('id').value = book.id;
		                document.getElementById('name').value = book.name;
		                document.getElementById('description').value = book.description;
		                document.getElementById('price').value = book.price;
		            })
		            .catch(error => {
		                console.error('Error:', error);
		            });
		        }