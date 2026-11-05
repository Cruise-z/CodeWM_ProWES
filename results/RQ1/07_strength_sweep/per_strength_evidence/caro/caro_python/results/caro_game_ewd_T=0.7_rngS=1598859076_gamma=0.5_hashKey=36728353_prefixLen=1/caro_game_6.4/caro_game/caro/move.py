"""Immutable record class for tracking game moves.

This module defines the Move data class which records each move made in the
Caro game. Each instance captures the row, column, and player who made the move.
Moves are appended to the game history upon successful completion.

The Move class is designed to be immutable and frozen, ensuring that historical
records remain consistent throughout the game lifecycle.
"""

from dataclasses import dataclass
from typing import Any

from caro.types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    Each Move instance captures a player's action by storing:
        - row (int): The horizontal position (0-based index) on the board
        - col (int): The vertical position (0-based index) on the board
        - player (Player): The player who made the move (either X or O)
    """

    row: int
    col: int
    player: Player

    def __post_init__(self) -> None:
        """Validate the integrity of the Move instance after creation.

        Ensures the row and column values are non-negative integers.
        """
        if self.row < 0 or self.col < 0:
            raise ValueError("Move coordinates must be non-negative")