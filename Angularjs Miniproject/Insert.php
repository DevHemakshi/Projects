<?php

header("Content-Type: application/json; charset=UTF-8");

// ==========================
// DATABASE CONNECTION
// ==========================

$connect = mysqli_connect(
    "localhost",
    "root",
    "Hema",
    "sam"
);

if (!$connect) {
    echo json_encode([
        "success" => false,
        "message" => "Database connection failed"
    ]);
    exit;
}


// ==========================
// GET ANGULARJS JSON DATA
// ==========================

$input = file_get_contents("php://input");

$data = json_decode($input, true);

if (!$data) {
    echo json_encode([
        "success" => false,
        "message" => "No data received"
    ]);
    exit;
}


// ==========================
// GET VALUES
// ==========================

$first_name = isset($data["firstname"])
    ? trim($data["firstname"])
    : "";

$last_name = isset($data["lastname"])
    ? trim($data["lastname"])
    : "";

$btnName = isset($data["btnName"])
    ? $data["btnName"]
    : "Add";

$id = isset($data["id"])
    ? intval($data["id"])
    : 0;


// ==========================
// VALIDATION
// ==========================

if ($first_name === "") {

    echo json_encode([
        "success" => false,
        "message" => "First name is required"
    ]);

    exit;
}


if ($last_name === "") {

    echo json_encode([
        "success" => false,
        "message" => "Last name is required"
    ]);

    exit;
}


// ==========================
// UPDATE RECORD
// ==========================

if ($btnName === "Update" && $id > 0) {

    $stmt = mysqli_prepare(
        $connect,
        "UPDATE tbl_user
         SET first_name = ?, last_name = ?
         WHERE id = ?"
    );

    mysqli_stmt_bind_param(
        $stmt,
        "ssi",
        $first_name,
        $last_name,
        $id
    );


    if (mysqli_stmt_execute($stmt)) {

        echo json_encode([
            "success" => true,
            "message" => "Record Updated Successfully"
        ]);

    } else {

        echo json_encode([
            "success" => false,
            "message" => "Database Error: " . mysqli_stmt_error($stmt)
        ]);
    }


    mysqli_stmt_close($stmt);

}


// ==========================
// INSERT RECORD
// ==========================

else {

    $stmt = mysqli_prepare(
        $connect,
        "INSERT INTO tbl_user (first_name, last_name)
         VALUES (?, ?)"
    );

    mysqli_stmt_bind_param(
        $stmt,
        "ss",
        $first_name,
        $last_name
    );


    if (mysqli_stmt_execute($stmt)) {

        echo json_encode([
            "success" => true,
            "message" => "Record Inserted Successfully",
            "id" => mysqli_insert_id($connect)
        ]);

    } else {

        echo json_encode([
            "success" => false,
            "message" => "Database Error: " . mysqli_stmt_error($stmt)
        ]);
    }


    mysqli_stmt_close($stmt);
}


// ==========================
// CLOSE CONNECTION
// ==========================

mysqli_close($connect);

?>
