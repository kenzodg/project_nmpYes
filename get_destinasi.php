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

    $user_id = 0;
    if (isset($_POST['user_id'])) {
        $user_id = (int) $_POST['user_id'];
    }

    $sql = "SELECT * FROM destinasi";
    $stmt = $c->prepare($sql);
    $stmt->execute();
    $result = $stmt->get_result();
    $array = array();
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            $id = $row["id"];
            //cek apakah destinasi ini sudah difavoritkan user
            $sql2 = "SELECT * FROM favorit WHERE destinasi_id = $id AND user_id = $user_id";
            $stmt2 = $c->prepare($sql2);
            $stmt2->execute();
            $result2 = $stmt2->get_result();
            $row["is_favorit"] = $result2->num_rows;
            $array[] = $row;
        }
        echo json_encode(array('result' => 'SUCCESS', 'data' => $array));
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'No data found'));
    }
?>
