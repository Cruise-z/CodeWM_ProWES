"""Custom exception types for the Caro game.

These exceptions are raised when move validations fail or when trying to make 
moves on a concluded game.
"""

class InvalidMoveError(Exception):
    """ Raised when a proposed move isinvalid during an in-progress game.

    This applies to moves that are:
    - Out-of-bounds
    - Attempt to occupy a non-empty cell
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """ Raised when trying to make a move on a concluded game.

    A game is concluded when it reaches Status.X_WON, Status.O_WON or Status.DRAW
    """

    def __init__(self, message: str = "Cannot make a move: game is over"):
        self.message = message
        super().__init__(self.message)