"""Custom exceptions for the Caro game."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy a cell
    that is already occupied.
    """

class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move in a game that is already won
    or drawn.
    """