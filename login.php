<?php
    header("Access-Control-Allow-Origin: *");
    header("Content-Type: application/json; charset=utf-8");

    try {
        $c = new mysqli("localhost", "root", "", "tripyukdb");
    } catch (Exception $e) {
        $info = array(
            "result" => "ERROR",
            "message" => $e->getMessage()
        );
        echo json_encode($info);
        die();
    }
    $c->set_charset("UTF8");

    if (isset($_POST['email']) && isset($_POST['password'])) {
        $email = $_POST['email'];
        $password = $_POST['password'];

        $sql = "SELECT id, email, nama FROM users WHERE email = ? AND password = ?";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("ss", $email, $password);
        $stmt->execute();
        $result = $stmt->get_result();
        $array = array();

        if ($result->num_rows > 0) {
            while ($row = $result->fetch_assoc()) {
                $array[] = $row;
            }
            echo json_encode(array('result' => 'SUCCESS', 'data' => $array));
        } else {
            echo json_encode(array('result' => 'ERROR', 'message' => 'Email atau password salah'));
        }
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'email dan password is required'));
    }
?>
