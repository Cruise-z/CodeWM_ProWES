"""Custom exception types for the Caro game.

These exceptions are raised when move validations fail or when trying to make 
moves on a concluded game.
"""

class InvalidMoveError(Exception):
    """Raised when a proposed move is invalid due to game rules.

    This error is triggered during move processing in the CaroGame class when:
    - The coordinates are outside the board boundaries
    - The cell at the specified coordinates is already occupied
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """Raised when trying to make a move on a concluded game.

    This error is triggered during move processing in the CaroGame class when
    the current game status is not Status.IN_PROGRESS, meaning that the game
    is already over either by win or draw conditions.
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)