"""Custom exception types for the Caro game."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This exception is raised when a move is attempted that violates game
    rules, such as moving out-of-bounds or on an occupied cell,
    while the game is still in progress.
    """


class GameOverError(Exception):
    """Raised when a move is attempted after the game has ended.

    This exception is raised when a move is attempted when the game
    is already over (either due to a win or a draw).
    """