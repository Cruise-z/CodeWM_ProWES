"""Domain-specific exceptions for Caro game logic.

These exceptions signal semantic errors during gameplay and
help maintain game invariants by providing clear error conditions
that can be distinguished programmatically.

Classes:
    InvalidMoveError:Raised when a attempted move is invalid
    (out of bounds or cell occupied).
    GameOverError:Raised when attempting to make a move after the
    game has already ended (in a won or drawn state).
"""

## caro/errors.py

class InvalidMoveError(Exception):
    """Exception raised when a move is invalid.

    This occurs when attempting to place a marker at a
    coordinate outside the board or onto an already occupiedcell.
    """

class GameOverError(Exception):
    """Exception raised when attempting to make a move after thegame is over.

    This happens if amoveis attempted after thegamehasalreadyended
    (either due toa win or draw).
    """