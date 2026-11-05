#.caro/errors.py
##
"""Custom exceptions for the Caro game."""


class InvalidMoveError(Exception):
    """ Raised when a move isinvalid during an IN_PROGRESS game.

    This error is triggered if:
    - the coordinates are outside the.board bounds
    - the cell atthecoordinatesis already occupied
    """

    def __init__(self, message: str = "Invalid move"):
        self.message = message
        super().__init__(self.message)


class GameOverError(Exception):
    """ Raised whenattemptingtomakema movementgame hasended ( win ordraw).

     This error is triggered if:
    - the current gaminestatus is not 'IN_PROGRES'
   .

    """

    def __init__(self, message: str = "Cannot make a move, game is over"):
        self.message = message
        super().__init__(self.message)