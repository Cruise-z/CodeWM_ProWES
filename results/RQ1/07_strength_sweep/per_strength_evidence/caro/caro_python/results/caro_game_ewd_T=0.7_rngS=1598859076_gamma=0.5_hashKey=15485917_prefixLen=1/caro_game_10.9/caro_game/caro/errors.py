"""Custom exception types for the Caro game.

These exceptions are raised when move validations fail or when trying to make a
move on a concluded game.

Classes:
    InvalidMoveError: Raised when a proposed move isinvalid (e.g. out-of-bounds or occupied cell)
    GameOverError: Raised when trying to make a move when the game status
                   indicates the game is already over.
"""

class InvalidMoveError(Exception):
    """Raised when a proposed move isinvalid (e.g. out-of-bounds or occupied cell)"""

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when trying to make a move when the game status
    indicates the game is already over.
    """

    def __init__(self, message: str = "Cannot make a move, game is over"):
        self.message = message
        super().__init__(self.message)