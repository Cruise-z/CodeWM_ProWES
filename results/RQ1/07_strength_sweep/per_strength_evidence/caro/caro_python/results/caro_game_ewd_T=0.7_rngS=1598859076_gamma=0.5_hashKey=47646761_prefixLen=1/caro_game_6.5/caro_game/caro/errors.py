"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API.
They are intended to be imported and used by clients of the library,
not by the internal implementation details.

Classes:
    InvalidMoveError: Raised when an attempted move is invalid during gameplay.
    GameOverError: Raised when an attempt is made to make a move after the game has ended.
"""

class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move is invalid during gameplay.
    
    This includes moves that are:
    - Out-of-bounds
    - On an already occupied cell
    
    This exception is only raised while the game status is IN_PROGRESS.
    """
    pass


class GameOverError(Exception):
    """
    Exception raised when an attempt is made to make a move after the game has ended.
    
    This includes moves made after a player has won or the board has reached a draw state.
    """
    pass