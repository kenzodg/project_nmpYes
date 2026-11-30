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

    if (isset($_POST['user_id']) && isset($_POST['destinasi_id']) && isset($_POST['status'])) {
        $user_id = (int) $_POST['user_id'];
        $destinasi_id = (int) $_POST['destinasi_id'];
        $status = (int) $_POST['status'];

        //hapus agar data favorit tidak double
        $sql = "DELETE FROM favorit WHERE user_id = ? AND destinasi_id = ?";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("ii", $user_id, $destinasi_id);
        $stmt->execute();

        //tambah favorite
        if ($status == 1) {
            $sql = "INSERT INTO favorit (user_id, destinasi_id) VALUES (?, ?)";
            $stmt = $c->prepare($sql);
            $stmt->bind_param("ii", $user_id, $destinasi_id);
            $stmt->execute();
        }

        echo json_encode(array('result' => 'SUCCESS', 'message' => 'favorit updated'));
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'user_id, destinasi_id, dan status is required'));
    }
?>
