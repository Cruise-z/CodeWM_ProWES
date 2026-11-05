"""Custom exceptions for the Caro game."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or on occupied cells.
    The message must be informative but tests rely only on type.
    """


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move after a win or draw.
    Tests rely on type.
    """