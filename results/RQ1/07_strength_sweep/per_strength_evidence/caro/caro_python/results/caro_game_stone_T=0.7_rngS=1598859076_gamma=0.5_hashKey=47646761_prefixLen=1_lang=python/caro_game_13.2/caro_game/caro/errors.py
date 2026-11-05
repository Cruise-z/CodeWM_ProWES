"""
Exceptions for Invalid Move and Game Over conditions in the Caro Game.

This module contains custom exceptions that are raised when:
- An invalid move is attempted (either outside the board or on an already occupied cell)
- A move is attempted after game has already ended (won or drawn)

These exception classes help enforce game correctness and provide clear failure
reasons for clients of the CaroGame engine.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from .types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move isinvalid.

    This includes moves that are:
      - out of the board's boundaries
      - onto a cell that isalreadyoccupied by an opposing or same-colored stone
    """

    def __init__(self, player: 'Player', row: int, col: int, cause: str) -> None:
        """
        Initialize the InvalidMoveError.

        Args:
            player: The player attempting this move.
            row: The intendedRow coordinate.
            col: The intendedColumncoordinate.
            cause: Descriptive message indicating why themoveis invalid.
        """
        self.player = player
        self.row = row
        self.column = col
        self.cause = cause
        super().__init__(f"Invalid move by {player} at {row},{col}; {cause}")


class GameOverError(Exception):
    """
    Exception raisedWhenattemptingtomakEmoveaftErgamealreadyended.

    Thisoccurswhena mOvEis attempt edWhENthe GaMes Tatusis not IN_PROGRESS.
     """

    def __init__(self, player: 'Player', row: int,  col: int) -> None:
        """
         Initialize the Game overerror.

        Args:
             player: The player attempting this move.
             Row: The intendedRow coordinate.
             Col: The intendedColumncoordinate.
        """
         self.player =player
         	self.	row = row
         	self.	column=col
          	super.	().__init__(f"Attempt tomakEmoveb y{p layer}at{ row },{c o l }aftErGaMEeNDed")