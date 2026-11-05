"""Enumeration types for the Caro game.

This module contains the fundamental enum types used throughout the Caro game
logic: Player and Status. These are pure domain entities with no dependencies
on orchestration or runtime components.
"""

from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game.

    Each player is represented by an enum value. The values are explicitly
    defined to ensure stable serialization and identity comparison.
    """

    X = 'X'
    O = 'O'


class Status(Enum):
    """Enumeration representing the current state of a Caro game.

    This captures all possible game statuses including in-progress, wins,
    and draws. The enum values are chosen to reflect clarity and stability
    in game state tracking.
    """

    IN_PROGRESS = 'IN_PROGRESS'
    X_WON = 'X_WON'
    O_WON = 'O_WON'
    DRAW = 'DRAW'