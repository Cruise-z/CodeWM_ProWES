"""Enumeration types for the Caro game.

This module contains the fundamental enum types used throughout the Caro game
logic. Player and Status are pure enumerations that define the valid game
states and participant roles. These must not import from any engine modules
to preserve the dependency hierarchy.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the players in the Caro game.

    Each player is represented as an enum value:
        - Player.X: Represents the 'X' player
        - Player.O: Represents the 'O' player
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the status of the Caro game.

    Each status indicates a different phase or outcome of the game:
        - Status.IN_PROGRESS: Game is ongoing
        - Status.X_WON: Player 'X' has won the game
        - Status.O_WON: Player 'O' has won the game
        - Status.DRAW: Game ends in a draw
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'