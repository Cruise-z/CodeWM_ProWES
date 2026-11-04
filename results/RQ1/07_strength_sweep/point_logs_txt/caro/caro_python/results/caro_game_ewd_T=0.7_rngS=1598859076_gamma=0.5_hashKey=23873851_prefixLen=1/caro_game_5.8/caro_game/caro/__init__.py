"""Public API for the Caro game implementation."""

# Export the main game engine and supporting types
from .game import CaroGame
from .types import Player, Status
from .move import Move
from .errors import InvalidMoveError, GameOverError

# Ensure that importing this package does not trigger any side effects
# All imports are deferred until explicitly needed
__all__ = [
    "CaroGame",
    "Player",
    "Status",
    "Move",
    "InvalidMoveError",
    "GameOverError",
]