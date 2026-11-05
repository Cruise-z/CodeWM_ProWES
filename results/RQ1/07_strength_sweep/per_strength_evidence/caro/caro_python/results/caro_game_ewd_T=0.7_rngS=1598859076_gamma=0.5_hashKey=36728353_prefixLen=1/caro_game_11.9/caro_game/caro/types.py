"""Enumerations for Caro game player types and game statuses.

This module contains immutable enumerated types for the Caro game domain,
representing players (X or O) and game statuses (IN_PROGRESS, X_WON, O_WON, DRAW).

Example Usage::
    
    from caro.types import Player, Status

    current = Player.X        # Player enumeration value
    result = Status.IN_PROGRESS  # Game status enumeration value
    is_game_over = result != Status.IN_PROGRESS  # Boolean check

Attributes:
    Player (Enum):
        Represent players of the Caro game.
        Members:
           X - First player
           O - Second Player
    Status (Enum):
        Represent states of the Caro game.
        Members:
           IN_PROGRESS  - Game in progress.
           X_WON       - Game over: Player X has won,
           X_WON       - Game over: Player Y (if applicable).
           DRAW        - Game over: Tie/drawl.
"""
from enum import Enum

class Player(Enum):
    """Enumeration for game players."""
    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration for game statuses."""
    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'