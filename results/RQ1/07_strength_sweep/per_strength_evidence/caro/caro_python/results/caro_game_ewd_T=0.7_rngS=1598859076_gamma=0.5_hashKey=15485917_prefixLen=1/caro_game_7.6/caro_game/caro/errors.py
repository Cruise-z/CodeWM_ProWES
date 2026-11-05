"""Custom exception types for the Caro game.

These exceptions are raised when move validation fails or when trying to make a
move on a concluded game.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are:
    - Out-of-bounds
    - Attempt to place on an occupied cell
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This happens when trying to make a move when the game status is not
    IN_PROGRESS, i.e., the game has already ended with a win or a draw.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)