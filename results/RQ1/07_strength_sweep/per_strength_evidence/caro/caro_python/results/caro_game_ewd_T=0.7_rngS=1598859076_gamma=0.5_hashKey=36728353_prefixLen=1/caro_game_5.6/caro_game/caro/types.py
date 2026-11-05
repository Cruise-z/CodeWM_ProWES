"""Enumeration types for the Caro game domain.

This module contains the fundamental enumeration types used throughout the
Caro game implementation. These include the players (X and O) and game statuses
(IN_PROGRESS, X_WON, O_WON, DRAW).

The enums are designed to be immutable and provide clear symbolic representation
of game state without requiring string-based comparison or complex behavior.
"""

from enum import Enum

__all__ = ["Player", "Status"]


class Player(Enum):
    """Enumeration representing the two players in a Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the various states of a Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"