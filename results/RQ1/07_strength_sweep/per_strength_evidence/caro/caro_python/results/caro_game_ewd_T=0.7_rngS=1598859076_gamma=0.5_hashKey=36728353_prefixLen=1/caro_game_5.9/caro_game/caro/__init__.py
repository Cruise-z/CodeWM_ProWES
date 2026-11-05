"""Public API export for the Caro game implementation.

This module serves as the single entry point for the Caro game package.
It exports all publicly accessible classes, enums, and exceptions without
executing any code at import time, ensuring clean dependency management
and adherence to the domain decomposition principles.
"""

# Export all public symbols to make them available to consumers of the package
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]

# Import all domain entities and components to make them available through this package interface
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .game import CaroGame