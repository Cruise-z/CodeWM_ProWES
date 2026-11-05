"""
Error definitions for the Caro game.
These are the standard exceptions raised during gameplay.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS."""
    pass


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended."""
    pass