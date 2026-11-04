"""Exception types for Caro game validation errors."""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This includes moves that are out-of-bounds or place a stone on an
    already occupied cell.
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when attempting to move after the game has ended.

    This occurs when trying to make a move when the game status is
    not IN_PROGRESS (i.e., when there's a winner or a draw).
    """

    def __init__(self, message: str = "Game is over"):
        self.message = message
        super().__init__(self.message)