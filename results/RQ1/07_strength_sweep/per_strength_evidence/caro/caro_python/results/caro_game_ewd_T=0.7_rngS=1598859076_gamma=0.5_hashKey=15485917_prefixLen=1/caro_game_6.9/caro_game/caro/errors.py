"""Custom exception types for the Caro game.

This module defines the foundational exception types used to signal
invalid moves and attempts to make moves after the game has ended.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or attempt to occupy
    a non-empty cell. The message must be informative but tests rely
    only on the exception type for verification.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This applies when trying to make a move when the game status
    is X_WON, O_WON, or DRAW. Tests rely on the exception type for verification.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)