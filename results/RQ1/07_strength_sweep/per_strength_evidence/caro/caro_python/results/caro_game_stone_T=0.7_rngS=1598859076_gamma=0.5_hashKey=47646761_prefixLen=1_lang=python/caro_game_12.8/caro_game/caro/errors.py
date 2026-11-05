"""
Exceptions raised for game rule violations and illegal operations.

This module contains custom exceptions that are signaled when:
- An invalid move is attempted (InvalidMoveError)
- An operation is performed on a completed game (GameOverError)

These exception classes do not contain any additional functionality
 beyond basic Exception inheritance. They allow tests
 to distinguish between different categories of failure
 by their types.
"""

class InvalidMoveError(Exception):
    """
    Exception raised for illegal moves during gameplay.

    This exception is triggered when an attempt is made to place
    a stone in a cell that is either outside the board bounds
    or already occupied, *and* the game is still in_progress.
    """

    pass

class GameOverError(Exception):
    """
    Exception raised for moves or other operations attempted after game completion.

    This exception is triggered either:
      - When trying to make any further move in a game that is no longer active,
         i.e. has already ended in a draw or a player has Won.
      - Or when an attempt is mode at any point to reset an ongoing game.
        (Note: reset is currently not used in the canonical sequence).
    """

    pass