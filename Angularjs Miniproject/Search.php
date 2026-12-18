<?php

header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=UTF-8");

// Get data sent by AngularJS
$form_data = json_decode(file_get_contents("php://input"), true);

// Database connection
$conn = new mysqli("localhost", "root", "Hema", "sam");

// Check connection
if ($conn->connect_error) {
    echo json_encode([
        "status" => "error",
        "message" => "Database connection failed"
    ]);
    exit;
}

// Get search values
$firstname = isset($form_data["firstname"]) ? trim($form_data["firstname"]) : "";
$lastname  = isset($form_data["lastname"]) ? trim($form_data["lastname"]) : "";

// SQL query
$sql = "SELECT id, first_name, last_name
        FROM tbl_user
        WHERE first_name LIKE ?
        OR last_name LIKE ?
        ORDER BY first_name ASC";

// Prepare query
$stmt = $conn->prepare($sql);

if (!$stmt) {
    echo json_encode([
        "status" => "error",
        "message" => "Query preparation failed"
    ]);
    exit;
}

// Add % for partial search
$firstname = "%" . $firstname . "%";
$lastname  = "%" . $lastname . "%";

// Bind parameters
$stmt->bind_param("ss", $firstname, $lastname);

// Execute
$stmt->execute();

// Get result
$result = $stmt->get_result();

// Store records
$records = [];

while ($row = $result->fetch_assoc()) {

    $records[] = [
        "id" => $row["id"],
        "first_name" => $row["first_name"],
        "last_name" => $row["last_name"]
    ];
}

// Return JSON
echo json_encode([
    "records" => $records
]);

// Close
$stmt->close();
$conn->close();

?>
