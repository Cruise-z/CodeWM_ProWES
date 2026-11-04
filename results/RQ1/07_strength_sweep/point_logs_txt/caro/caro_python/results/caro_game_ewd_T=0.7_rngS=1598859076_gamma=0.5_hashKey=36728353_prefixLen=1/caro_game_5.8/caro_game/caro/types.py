"""Enumeration types for the Caro game domain.

This module contains the fundamental enumeration types used throughout the
Caro game implementation. These include the players (X and O) and game statuses
(IN_PROGRESS, X_WON, O_WON, DRAW).

The enums are designed to be immutable and provide clear symbolic representation
of game state without requiring string-based comparison or complex behavior.
"""

# The module follows the domain decomposition where foundational types like
# enums are pure and must not import from engines or entrypoints. This ensures
# clean dependency structure and prevents cyclic imports.

__all__ = ["Player", "Status"]


from enum import Enum


class Player(Enum):
    """Enumeration representing the two players in a Caro game."""

    X = "X"
    O = "O"


class Status(Enum):
    """Enumeration representing the current status of a Caro game."""

    IN_PROGRESS = "IN_PROGRESS"
    X_WON = "X_WON"
    O_WON = "O_WON"
    DRAW = "DRAW"