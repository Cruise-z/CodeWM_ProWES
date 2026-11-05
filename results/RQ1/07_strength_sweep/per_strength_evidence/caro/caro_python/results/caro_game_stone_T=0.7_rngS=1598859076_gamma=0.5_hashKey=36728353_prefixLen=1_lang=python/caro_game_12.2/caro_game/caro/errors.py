"""Domain-specific exceptions for Caro game logic."""

class InvalidMoveError(Exception):
    """ raised when a move is invalid while the game is in progress
    (e.g., out-of-bounds or cell occupied).
    Message must be informative but tests rely only on type.
    """


class GameOverError(Exception):
    """raised when attempting to make a move after the game has ended (win or draw).
    Tests relies on type.
    """