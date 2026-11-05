"""Custom exception types for the Caro game.

These exceptions are raised when move validation fails or when trying to make a
move on a concluded game.

Classes:
    InvalidMoveError: Raised when a move isinvalid (e.g. out-of-bounds or occupied).
    GameOverError: Raised when trying to make a move after the game has ended.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or place a stone on an
    occupied cell. The message must be informative but tests rely only on the
    type for verification.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when trying to make a move after the game has ended.

    This is triggered when attempting to move when the game status
    is X_WON, O_WON or DRAW. Tests rely only on the type for verification.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)