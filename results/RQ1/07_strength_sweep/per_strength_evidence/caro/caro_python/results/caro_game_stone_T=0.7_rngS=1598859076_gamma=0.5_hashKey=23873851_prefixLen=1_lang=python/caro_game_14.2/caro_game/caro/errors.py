"""Custom exceptions for the CaroGame implementation."""

class InvalidMoveError(ValueError):
    """ Raised when a move is invalid while the game is IN_PROGRESS.

    Examples include:
     - moving out-of-bounds,
     - moving to a cell that is already occupied.

    Message must be informative buttests rely only on type.
    """


class GameOverError(ValueError):
    """ Raised when a move is attempts after the game has ended (win or draw ).

    Tests will relyonly on type.
    """