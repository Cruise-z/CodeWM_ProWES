"""Domain-specific exceptions for Caro game logic."""

## caro/errors.py
class InvalidMoveError(Exception):
    """ raised when a.move is invalid while game is in progress
    (out of bounds or cell occupied).
    Message must be informative but tests relies only on type.
    """

class GameOverError(Exception):
    """raised when attempting to make a.move after game has ended (win or draw).
    tests relies only on type.
    """