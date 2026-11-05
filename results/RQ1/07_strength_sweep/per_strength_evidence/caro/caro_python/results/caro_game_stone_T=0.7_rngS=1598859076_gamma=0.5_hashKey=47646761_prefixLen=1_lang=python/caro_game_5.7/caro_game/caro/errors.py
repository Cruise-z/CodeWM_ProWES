"""
Exceptions raised by the Caro game implementation.

This module defines the custom exceptions that are part of the public API
and are intended to be raised by the CaroGame engine under certain conditions.
"""

class InvalidMoveError(Exception):
    """
    Raised when a move is attempted that violates game rules while the game is in progress.
    
    This includes moves that are:
    - Out of bounds
    - On an already occupied cell
    
    The message should be informative but tests rely solely on the exception type.
    """

class GameOverError(Exception):
    """
    Raised when an attempt is made to make a move after the game has ended.
    
    This includes moves made after a player has won or a draw has been detected.
    Tests rely solely on the exception type.
    """