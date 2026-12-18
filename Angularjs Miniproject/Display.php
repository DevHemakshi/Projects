<?php

header("Access-Control-Allow-Origin: *");
header("Content-Type: application/json; charset=UTF-8");

// ==========================
// DATABASE CONNECTION
// ==========================

$conn = new mysqli(
    "localhost",
    "root",
    "Hema",
    "sam"
);


// Check connection
if ($conn->connect_error) {

    echo json_encode([
        "success" => false,
        "message" => "Database connection failed",
        "records" => []
    ]);

    exit;
}


// ==========================
// SELECT ALL RECORDS
// ==========================

$sql = "SELECT id, first_name, last_name
        FROM tbl_user
        ORDER BY id DESC";


$result = $conn->query($sql);


// Check query
if (!$result) {

    echo json_encode([
        "success" => false,
        "message" => "Database query failed: " . $conn->error,
        "records" => []
    ]);

    $conn->close();

    exit;
}


// ==========================
// CREATE RECORDS ARRAY
// ==========================

$records = [];

while ($row = $result->fetch_assoc()) {

    $records[] = [
        "id" => (int)$row["id"],
        "first_name" => $row["first_name"],
        "last_name" => $row["last_name"]
    ];
}


// ==========================
// SEND JSON RESPONSE
// ==========================

echo json_encode([
    "success" => true,
    "records" => $records
]);


// ==========================
// CLOSE CONNECTION
// ==========================

$conn->close();

?>
