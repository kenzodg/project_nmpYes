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

    if (isset($_POST['id']) && isset($_POST['user_id'])) {
        $id = (int) $_POST['id'];
        $user_id = (int) $_POST['user_id'];
        $sql = "DELETE FROM rencana WHERE id = ? AND user_id = ?";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("ii", $id, $user_id);
        $stmt->execute();
        echo json_encode(array('result' => 'SUCCESS', 'message' => 'Rencana dihapus'));
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'id dan user_id is required'));
    }
?>
