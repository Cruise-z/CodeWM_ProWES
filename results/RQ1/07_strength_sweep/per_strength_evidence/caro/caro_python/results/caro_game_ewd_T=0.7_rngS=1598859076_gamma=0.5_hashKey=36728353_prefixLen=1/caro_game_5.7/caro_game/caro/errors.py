"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised when game logic detects
invalid states or conditions, ensuring precise error signaling for various
failure modes during gameplay.
"""

# The module follows the domain decomposition where foundational error types
# must not import from engines or entrypoints. This ensures clean dependency
# structure and prevents cyclic imports.

__all__ = ["InvalidMoveError", "GameOverError"]


class InvalidMoveError(Exception):
    """Exception raised when a move is invalid.

    This error is thrown when a player attempts to make a move that is not
    allowed, such as placing a stone outside the board or on an occupied cell
    while the game is in progress.
    """

    pass


class GameOverError(Exception):
    """Exception raised when attempting to make a move after the game has ended.

    This error is thrown when a player tries to make a move after the game
    has already been won or drawn.
    """

    pass