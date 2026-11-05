"""Domain-specific exceptions for Caro game logic.

This module defines custom exceptions that are raised during game operations
to indicate invalid states or invalid moves. These exceptions must not import
any orchestration modules to maintain a clear dependency hierarchy.
"""

# Note: In Python, exceptions should be defined at module level.
# The typing and documentation follow Google style guidelines.

class InvalidMoveError(Exception):
    """Raised when a move is invalid.

    This occurs when:
        - A move is attempted while game is not in progress.
        - Position is out of the board boundaries.
        - Position is already occupied by another player.

    Message must be informative but tests depend on type only,
    so specific message content isn't tested.
    """


class GameOverError(Exception):
    """Raised when attempting to make a move after game has ended.

    This happens if trying to make a move when the status is either:
        - Status.X_WON
        - Status.O_WON
        - Status.DRAW

    Message must be informative but tests depend on type only,
    so specific message content isn't tested.
    """