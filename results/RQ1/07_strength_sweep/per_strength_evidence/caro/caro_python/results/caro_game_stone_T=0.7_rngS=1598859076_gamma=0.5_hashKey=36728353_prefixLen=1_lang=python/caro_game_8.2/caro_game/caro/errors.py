"""Domain-specific exceptions for Caro game logic.

These exceptions are raised when game operations are invalid or when
attempting to make moves past the end of the game.
"""

from typing import NoReturn


class InvalidMoveError(Exception):
    """Raised when a move is invalid while the game is IN_PROGRESS.

    This occurs when:
    - The move is outside the board boundaries.
    - The target cell is already occupied.

    Message must be informative but tests rely only on type.
    """

    def __init__(self, message: str = "Invalid move"):
        """
        Args:
            message: Human-readable explanation of the invalidity.
        """
        super().__init__(message)


class GameOverError(Exception):
    """Raised when attempting to make a move after the game has ended.

    This occurs when:
    - The game has already been won by one of the players.
    - The game has ended in a draw.

    Tests rely only on type.
    """

    def __init__(self, message: str = "Cannot move: game is over") -> NoReturn:
        """
        Args:
            message: Human-readable explanation of why move is not allowed.
        """
        super().__init__(message)