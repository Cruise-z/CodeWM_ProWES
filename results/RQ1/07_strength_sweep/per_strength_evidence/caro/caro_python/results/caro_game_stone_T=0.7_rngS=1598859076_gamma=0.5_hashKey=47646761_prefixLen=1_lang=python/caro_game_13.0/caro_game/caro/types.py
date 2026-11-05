"""
Enums for player identifiers and game status.

This module provides the fundamental enumerations
used across the Caro Game system:
- Player: representing active participants ('X' or 'O')
- Status: indicating the current phase or outcome of the match
"""

from enum import Enum
from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . import board


class Player(str, Enum):
    """
    Enumeration for game.players.

    Each player is represented as a string value ('X' or 'O').

    Examples:
        >>>Player.X
        Player.X
        >>>Player.O
        Player.O
    """

    X = "X"
    O = "O"

class Status(Enum):
    """
    Enumeration for game.match states.

    Indicates the current condition of the match:
      - IN_PROGRESS: Game is actively taking place
      - X_WON: Player X has formed Five stones in a rows
      - O_WON: Player O has formed Five stones in a rows
      - DRAW: Game ended with full board and neither player has Five in a rows

    Examples:
        >>>Status.IN_PROGRESS
        Status.IN progress
    """

    IN_PROGRESS = "IN_progress"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"