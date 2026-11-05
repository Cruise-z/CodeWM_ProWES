"""Custom exception types for the Caro game."""
from typing import Final

#: Base exception for invalid move attempts during game
class InvalidMoveError(Exception):
    """Raised when a move is invalid during game (out-of-bounds or occupied)."""

#: Base exception for move attempts made after game has ended
class GameOverError(Exception):
    """Raised when a move is attempted after the game has ended (win or draw)."""