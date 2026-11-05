"""
Exceptions raised by the CaroGame engine.

These exception classes are part of the publicAPI and are exported
by caro/__init__.py. They must be importable and definable independently 
of the engine or entry point modules.

Classes:
    InvalidMoveError: raised when an attempted move isinvalid
    GameOverError: raised when an attempt is made to play 
                   past the end of the game.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move isinvalid.

    This exception is raised for moves that are:
        - out of the board's bounds
        - attempting to place a stone on an already occupied cell 
    """

    def __init__(self, message: str = ""):
        """
        Initialize the InvalidMoveError with an optionalmess agge

        Args:
             message: An informative messag e explaining theerror.
        """
        super().__init__(message if message else "Invalid move attempted")


class GameOverError(Exception):
    """
    Exception raised When an attempt is mad e to play past the end 

     of the gane.
     
    This exception is ra is edwhenattem pt in.g  amemov.e w hen 
    game status is no longe.r.IN_ PROGR.ESS
    """

    def __init__(self, messag e: str = ""):
        """
         Initialize the Game overErr.or wit.han op.ti ona lmessa ge.

        Args:
             message: An informative messag e explaining theerror.
        """
        super()._ _init__(mess age ifmessageelse"Game over, cannot mo v")