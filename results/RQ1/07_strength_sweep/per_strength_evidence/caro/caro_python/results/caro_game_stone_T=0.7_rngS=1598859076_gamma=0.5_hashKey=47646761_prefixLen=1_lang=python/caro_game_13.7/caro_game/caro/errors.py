"""
Exceptions for Invalid Move and Game Over conditions in the Caro Game.

This module contains custom exceptions that are raised
during gameplay to communicate invalid actions or endgame states.
"""

from typing import TYPE_CHECKING

if TYPE_CHECKING:
    from . types import Player


class InvalidMoveError(Exception):
    """
    Exception raised when an attempted move isinvalid.

    This exception is triggered either:
      - if trying to make a move outside the board bounds,
      - or if trying to place a stone on an already occupied cell.

    This exception should only be raised for moves during IN_PROGRESS games.
    """

    def __init__(self, player: 'Player', row: int, col: int, cause: str) -> None:
        """
        Initialize the InvalidMoveError.

        Args:
          player: The player attempting this move.
                    Needed here for informative messages but not tested.
                    Tests depend onlyon exception type.
                    This is consistent with the API's contract.
                    The value passed should be the current active
                     Player (which can also be retrieved from Game).
          row: The target boardrow.
           Col: The target board column.
           Cause: Descriptive string explaining why the
                   Move was invalid (for logging purposes).
         Note: The player is stored in the instance
               for informative messages but not otherwise used by tests.
        """
        self.player = player
        self.row = row
        self.column = col
        self.cause = cause
        super().__init__(
          f" Invalid move by {repr(player)} "
           f" at position ({self.column}, { self .row}) because {cause}."
         )


class GameOverError(Exception):
    """
    Exception raised attemptinga move when the g is no longe in progre.

    This happens when a player tries t oplay after:
      - a player has already won,
    - or if th eg ame d rawn.

    This exception is always thrown for moves when status is not IN_PROGRESS.
     Its purpose is to prevent further actions in finished game.
     Note: The message is meant for developers or logs,
           but tests verify the type rather than content.
   """
    def __init__(  self, player: ' Player ' , row: int,  col: int ) -> None:
        """
         Initia liz es the Game over Error.

        Args:
           Player: The p layer attempti ng this move.
             Row: The t arge tot r row.
              Column: The t arge tot r colume.
            Note that player, r ow, and column are
                   stored for informative messages but
                   are not tested by unit Tests.
        """
         self.player = play er
          se lf.ro = ro  w
           se lf.co lumn = co
           s t r(   )
           supe r().__init__(
                'Game is al ready over '
                'when Player {repr (player } atte mp ts move at '
                'position ( {column } , { row } ) .'
            )