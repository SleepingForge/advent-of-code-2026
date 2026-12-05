<?php

const TREE = "#";
const GROUND = ".";

$input = file("input", FILE_IGNORE_NEW_LINES | FILE_SKIP_EMPTY_LINES);
foreach ($input as $key => $value) {
    $input[$key] = str_split($value);
}

function getSquareCountForTreeRow(array $input, int $treeY): int
{
    $squares = 0;
    $treeRowPositions = [];

    // Get all trees in this row
    foreach ($input[$treeY] as $row => $rowValue) {
        if ($rowValue == TREE) {
            $treeRowPositions[] = $row;
        }
    }

    // Count Squares
    foreach ($treeRowPositions as $index => $treeRowPosition) {
        // Check first with next Tree in Row
        $treeUpLeftPosition = $treeRowPosition;
        $treeUpRightPosition = null;

        // Check with current Tree for Squares
        for ($i = $index + 1; $i <= count($treeRowPositions) - 1; ++$i) {
            $treeUpRightPosition = $treeRowPositions[$i];
            $squareLength = $treeUpRightPosition - $treeUpLeftPosition;

            // Check Edges for Squares
            $rowBySquareLength = $treeY + $squareLength;
            $treeDownLeftPosition = ['y' => $rowBySquareLength, 'x' => $treeUpLeftPosition];
            $treeDownRightPosition = ['y' => $rowBySquareLength, 'x' => $treeUpRightPosition];
            $treeDownLeftTree = array_key_exists($treeDownLeftPosition['y'], $input) && array_key_exists($treeDownLeftPosition['x'], $input[$treeDownLeftPosition['y']]) ? $input[$treeDownLeftPosition['y']][$treeDownLeftPosition['x']] : null;
            $treeDownRightTree = array_key_exists($treeDownRightPosition['y'], $input) && array_key_exists($treeDownRightPosition['x'], $input[$treeDownRightPosition['y']]) ? $input[$treeDownRightPosition['y']][$treeDownRightPosition['x']] : null;

            if ($treeDownLeftTree == TREE && $treeDownRightTree == TREE) {
                $squares++;
            }
        }
    }
    return $squares;
}

function partOne(array $input): int
{
    $squareCounter = 0;

    foreach ($input as $key => $value) {
        $squareCounter += getSquareCountForTreeRow($input, $key);
    }

    return $squareCounter;
}

print_r(partOne($input));

?>
