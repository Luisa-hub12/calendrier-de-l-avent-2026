<?php

namespace Rover;

class Rover
{
    public int $x = 0;
    public int $y = 0;
    public string $direction = "N";

    public function execute(string $commands): array
    {
        $lastResult = null;

        foreach (str_split($commands) as $command) {
            if ($command === "L") $lastResult = $this->turnLeft();
            if ($command === "R") $lastResult = $this->turnRight();
            if ($command === "M") $lastResult = $this->moveForward();
            if ($command === "B") $lastResult = $this->moveBackward();
            if ($command === "S") $lastResult = $this->scan();
            if ($command === "T") $lastResult = $this->teleport();
        }

        return [
            "position" => $this->getPosition(),
            "direction" => $this->direction,
            "lastScan" => $lastResult,
        ];
    }

    public function turnLeft(): string
    {
        $order = ["N", "W", "S", "E"];
        $this->direction = $order[(array_search($this->direction, $order) + 1) % 4];
        return $this->scan();
    }

    public function turnRight(): string
    {
        $order = ["N", "E", "S", "W"];
        $this->direction = $order[(array_search($this->direction, $order) + 1) % 4];
        return $this->scan();
    }

    public function moveForward(): string
    {
        if ($this->direction === "N") $this->y++;
        if ($this->direction === "S") $this->y--;
        if ($this->direction === "E") $this->x++;
        if ($this->direction === "W") $this->x--;
        return $this->scan();
    }

    public function moveBackward(): string
    {
        if ($this->direction === "N") $this->y--;
        if ($this->direction === "S") $this->y++;
        if ($this->direction === "E") $this->x--;
        if ($this->direction === "W") $this->x++;
        return $this->scan();
    }

    public function scan(): string
    {
        if (($this->x + $this->y) % 4 !== 0) {
            return "DANGER";
        } else {
            return "SAFE";
        }
    }

    public function teleport(): string
    {
        $this->x = 0;
        $this->y = 0;
        return $this->scan();
    }

    public function getPosition(): array
    {
        if (!($this->x === 0 && $this->y === 0) && ($this->x + $this->y) % 4 === 0) {
            $this->x++;
        }

        return [
            "x" => $this->x,
            "y" => $this->y,
        ];
    }
}
