<?php
    header("Access-Control-Allow-Origin: *");
    mysqli_report(MYSQLI_REPORT_ERROR | MYSQLI_REPORT_STRICT);
    try {
        $c = new mysqli("localhost", "root", "", "tripyukdb");
    } catch (mysqli_sql_exception $e) {
        $info = array(
            "result"    => "ERROR",
            "message"   => $e->getMessage()
        );
        echo json_encode($info);
        die();
    }
    $c->set_charset("UTF8");

    $user_id = 0;
    if (isset($_POST['user_id'])) {
        $user_id = (int) $_POST['user_id'];
    }

    // kata kunci pencarian dari Explore, kosong berarti tampilkan semua destinasi
    $cari = "";
    if (isset($_POST['cari'])) {
        $cari = $_POST['cari'];
    }
    $kata = "%" . $cari . "%";

    $sql = "SELECT * FROM destinasi WHERE nama LIKE ? OR lokasi LIKE ?";
    $stmt = $c->prepare($sql);
    $stmt->bind_param("ss", $kata, $kata);
    $stmt->execute();
    $result = $stmt->get_result();
    $array = array();
    if ($result->num_rows > 0) {
        while ($row = $result->fetch_assoc()) {
            $id = $row["id"];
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