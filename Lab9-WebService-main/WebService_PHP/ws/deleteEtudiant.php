<?php
if ($_SERVER["REQUEST_METHOD"] == "POST") {
    include_once '../service/EtudiantService.php';
    extract($_POST);
    $es = new EtudiantService();
    $es->delete($id);

    header('Content-Type: application/json');
    echo json_encode($es->findAllApi());
}
?>
