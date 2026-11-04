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

    This error is thrown when a game is in progress and the attempted move
    violates the game's rules, e.g., placing outside the board or on an occupied cell.

    Example usage:
        try:
            game.move(20, 20)  # Out of bounds
        except InvalidMoveError:
            # Handle invalid move here
            pass

    Message must be informative but tests depend solely on type identity,
    so specific message content isn't tested.
    """

    pass


class GameOverError(Exception):
    """Exception raised when attempting to make a move after the game has ended.

    This occurs when trying to call `game.move()` after a win or draw has already
    concluded the match.

    Example usage:
        game.move(7, 7)     # Win move for 'X'
        game.status()       # Returns Status.X_WON
        game.move(8, 8)     # Raises GameOverError

    Message must be informative but tests depend solely on type identity,
    so specific message content isn't tested.
    """

    pass