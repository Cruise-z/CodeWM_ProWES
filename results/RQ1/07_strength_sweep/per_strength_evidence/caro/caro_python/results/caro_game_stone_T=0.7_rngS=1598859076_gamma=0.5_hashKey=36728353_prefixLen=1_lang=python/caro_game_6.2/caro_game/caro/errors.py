"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised during game operations
to indicate invalid states or invalid moves. These exceptions must not import
any orchestration modules to maintain a clean dependency hierarchy.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This error is thrown when a player attempts to make a move that:
    - is out of the board boundaries
    - targets an already occupied cell
    """

    pass


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This error prevents players from making moves after a game has already
    concluded, either through a win or draw.
    """

    pass