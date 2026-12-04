<?php
    header("Access-Control-Allow-Origin: *");
    header("Content-Type: application/json; charset=utf-8");

    try {
        $c = new mysqli("127.0.0.1", "root", "", "tripyukdb");
    } catch (Exception $e) {
        $info = array(
            "result" => "ERROR",
            "message" => $e->getMessage()
        );
        echo json_encode($info);
        die();
    }
    $c->set_charset("UTF8");

    if (isset($_POST['email']) && isset($_POST['nama']) && isset($_POST['password'])) {
        $email = $_POST['email'];
        $nama = $_POST['nama'];
        $password = $_POST['password'];

        $sql = "SELECT * FROM users WHERE email = ?";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("s", $email);
        $stmt->execute();
        $result = $stmt->get_result();

        if ($result->num_rows > 0) {
            echo json_encode(array('result' => 'ERROR', 'message' => 'Email sudah terdaftar'));
        } else {
            $sql = "INSERT INTO users (email, nama, password) VALUES (?, ?, ?)";
            $stmt = $c->prepare($sql);
            $stmt->bind_param("sss", $email, $nama, $password);
            $stmt->execute();
            echo json_encode(array('result' => 'SUCCESS', 'message' => 'Registrasi berhasil, silakan login'));
        }
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'email, nama, dan password is required'));
    }
?>
