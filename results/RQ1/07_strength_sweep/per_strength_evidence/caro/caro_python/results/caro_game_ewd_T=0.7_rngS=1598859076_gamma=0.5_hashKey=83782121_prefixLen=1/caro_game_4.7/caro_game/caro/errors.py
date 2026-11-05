"""
Error definitions for the Caro game implementation.

This module defines the custom exceptions used throughout the Caro game
implementation. These errors are designed to be informative yet simple,
allowing tests to focus on exception types rather than detailed messages.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid during gameplay.

    This occurs when:
    - Attempting to make a move outside the board boundaries
    - Attempting to place a stone where one already exists

    The exception does not require a specific message since tests
    rely only on the type of exception raised.
    """


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when:
    - Attempting to make a move in a game that has already been won
    - Attempting to make a move in a game that has ended in a draw

    The exception does not require a specific message since tests
    rely only on the type of exception raised.
    """