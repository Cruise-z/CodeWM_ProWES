"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised when game rules are violated
or when operations are attempted at inappropriate times.
"""

class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
    - The move coordinates are out of bounds
    - The target cell is already occupied

    Message must be informative but tests rely only on type.
    """


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move when the game is already in a
    terminal state (either won or drawn).

    Tests rely on type only.
    """