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

    if (isset($_POST['user_id']) && isset($_POST['destinasi_id']) && isset($_POST['nama_perjalanan'])
        && isset($_POST['tanggal']) && isset($_POST['jenis']) && isset($_POST['menginap'])
        && isset($_POST['catatan'])) {
            
        $user_id = (int) $_POST['user_id'];
        $destinasi_id = (int) $_POST['destinasi_id'];
        $nama_perjalanan = $_POST['nama_perjalanan'];
        $tanggal = $_POST['tanggal'];
        $jenis = $_POST['jenis'];
        $menginap = (int) $_POST['menginap'];
        $catatan = $_POST['catatan'];

        $sql = "INSERT INTO rencana (user_id, destinasi_id, nama_perjalanan, tanggal, jenis, menginap, catatan)
                VALUES (?, ?, ?, ?, ?, ?, ?)";
        $stmt = $c->prepare($sql);
        $stmt->bind_param("iisssis", $user_id, $destinasi_id, $nama_perjalanan, $tanggal, $jenis, $menginap, $catatan);
        $stmt->execute();
        echo json_encode(array('result' => 'SUCCESS', 'message' => 'Rencana berhasil disimpan'));
    } else {
        echo json_encode(array('result' => 'ERROR', 'message' => 'Data rencana belum lengkap'));
    }
?>
