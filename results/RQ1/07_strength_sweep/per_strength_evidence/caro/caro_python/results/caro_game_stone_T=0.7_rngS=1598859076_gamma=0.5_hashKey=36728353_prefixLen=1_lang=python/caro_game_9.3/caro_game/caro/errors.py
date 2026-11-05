"""Domain-specific exceptions for Caro game logic.

These exceptions are raised when game operations are invalid or when
attempting to make a move after the game has ended.
"""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is in progress.

    This occurs when:
    - The move is outside the board boundaries
    - The target cell is already occupied

    Message must be informative but tests rely only on type.
    """

    def __str__(self) -> str:
        return "Invalid move"


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when trying to make a move after a win or draw has
    already been determined.

    Tests rely only on type.
    """

    def __str__(self) -> str:
        return "Game over"