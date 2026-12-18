<?php

header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=UTF-8");

// Get JSON data from AngularJS
$form_data = json_decode(file_get_contents("php://input"), true);

// Database connection
$con = new mysqli("localhost", "root", "Hema", "sam");

// Check database connection
if ($con->connect_error) {
    echo json_encode([
        "status" => "error",
        "message" => "Database connection failed"
    ]);
    exit;
}

// Check ID
if (!isset($form_data["id"]) || empty($form_data["id"])) {
    echo json_encode([
        "status" => "error",
        "message" => "ID is required"
    ]);
    $con->close();
    exit;
}

$id = (int)$form_data["id"];

// Delete query
$stmt = $con->prepare("DELETE FROM tbl_user WHERE id = ?");

if (!$stmt) {
    echo json_encode([
        "status" => "error",
        "message" => "Query preparation failed"
    ]);
    $con->close();
    exit;
}

// Bind ID
$stmt->bind_param("i", $id);

// Execute
if ($stmt->execute()) {

    if ($stmt->affected_rows > 0) {

        echo json_encode([
            "status" => "success",
            "message" => "Record Deleted Successfully"
        ]);

    } else {

        echo json_encode([
            "status" => "error",
            "message" => "Record not found"
        ]);
    }

} else {

    echo json_encode([
        "status" => "error",
        "message" => "Error deleting record"
    ]);
}

// Close
$stmt->close();
$con->close();

?>
