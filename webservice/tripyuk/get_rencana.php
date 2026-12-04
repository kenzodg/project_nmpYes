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

    if (isset($_POST['user_id'])) {
        $user_id = (int) $_POST['user_id'];
        $sql = "SELECT r.id, r.destinasi_id, d.nama AS nama_destinasi, d.image_url, r.nama_perjalanan,
                       r.tanggal, r.jenis, r.menginap, r.catatan
                FROM rencana AS r
                JOIN destinasi AS d
                ON r.destinasi_id = d.id
                WHERE r.user_id = ?";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("i", $user_id);
        $stmt->execute();
        $result = $stmt->get_result();
        $array = array();
        if ($result->num_rows > 0) {
            while ($row = $result->fetch_assoc()) {
                $array[] = $row;
            }
            echo json_encode(array('result' => 'SUCCESS', 'data' => $array));
        } else {
            echo json_encode(array('result' => 'ERROR', 'message' => 'No data found'));
        }
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'user_id is required'));
    }
?>
