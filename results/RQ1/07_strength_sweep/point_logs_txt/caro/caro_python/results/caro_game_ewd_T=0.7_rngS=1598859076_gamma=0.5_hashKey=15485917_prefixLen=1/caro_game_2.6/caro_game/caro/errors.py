"""Exception types for Caro game validation errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a non-empty cell.
    """

    pass


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move in a game that has
    already reached a terminal state (win or draw).
    """

    pass