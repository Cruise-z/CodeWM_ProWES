"""Enumeration types for the Caro game.

This module contains the fundamental enum types used throughout the Caro game
logic. Player and Status are pure enumerations that define the possible values
for game participants and states, respectively. These enums are designed to
be stable and not rely on string representations beyond simple equality checks.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    Each player is represented by an enum value, with 'X' and 'O' as the two
    possible players. The enum values are intentionally set as string constants
    for compatibility and clarity, though tests and logic should rely only on
    their stable identity and equality properties.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the current status of a Caro game.

    A game can be in one of four possible states:
    - IN_PROGRESS: The game is ongoing and no player has won yet.
    - X_WON: Player 'X' has won the game.
    - O_WON: Player 'O' has won the game.
    - DRAW: The game has ended in a draw with no winners.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'