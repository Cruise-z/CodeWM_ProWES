"""Immutable record for tracking game moves.

This module defines the Move data structure which records each action
taken during a Caro game. Each move captures the position where a player
placed their stone along with the player who made the move.
"""

from dataclasses import dataclass
from typing import Any

from .types import Player


@dataclass(frozen=True)
class Move:
    """Immutable record of a single move in the Caro game.

    A move is characterized by the row and column where a player
    placed their stone, along with the player who made the move.
    This class is designed to be hashable and suitable for use in
    data structures requiring immutable keys.
    """

    row: int
    """The row coordinate of the move."""

    col: int
    """The column coordinate of the move."""

    player: Player
    """The player who made the move."""

    def __post_init__(self) -> None:
        """Validate the integrity of the move after instantiation.

        Ensures the player is not None, preventing invalid instances.
        """
        if self.player is None:
            raise ValueError("Move player cannot be None.")