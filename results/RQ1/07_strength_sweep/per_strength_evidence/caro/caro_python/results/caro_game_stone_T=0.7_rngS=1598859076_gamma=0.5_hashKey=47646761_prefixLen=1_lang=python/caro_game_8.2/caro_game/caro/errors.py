"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the public API and are
used by the CaroGame engine to signal invalid operations
or game-ending states.
"""

class InvalidMoveError(Exception):
    """
    Raised when an attempted move is invalid while the game is in progress.

    This includes moves that are:
      - Out-of-bounds
      - On an already occupied cell

    This exception should only be raised for moves executed while the
    game status is `Status.IN_PROGRESS`. The message should be
    informative but tests typically rely solely on the type of the
    exception being raised.
    """

class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has already ended.

    This includes moves executed after:
      - A player has won
      - The game has resulted in a draw

    This exception is used to prevent further actions in a completed game.
    Tests typically rely solely on the type of the
    exception being raised.
    """