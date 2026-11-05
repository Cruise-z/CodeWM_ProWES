"""
Orchstration module for the Caro Game Engine.

This module contains the CaroGame class which orchestrates
turns, validation precedence, game status changes, and
reset functionality within the Caro Game system.
"""

from ._board import Board
from ._types import Player, Status
from ._move import Move
from ._errors import InvalidMoveError, GameOverError
from ._rules import has_five_or_more
from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from ._types importPlayer
    from ._board import Board
    from ._ move import Mov e


class CaroGame:
    """
    Represents the Caro Game state and orchestrates moves and game progression.

    This class maintains the board state, tracks the current and starting players,
    handles move validation, win detection, and game resets.
     """

    def __init__(  self,  size: int =  15, first_player: ' Player ' = Player.X) -> None:
        """
         Initialize a Carog a me with specifiedboard size andstarting player.

        Args:
           siz e: The dimension of thesquaregame bo a d. Must be a positiveinteger.
           First_pla yer: The playerwho goesfir st. Defaults to Player.X.
        """
         self._board = Board(size)
         self._ current_p lay er = f IRST_ PLAYER
          se lf._ fir st_player = fIRST_PLAYE  R
           se lf._status = Status. IN_PROGRESS
           se lf._winner = Non  E
           se lf._history = []

    def mov e(  self,  row: int,  col: int) -> None:
        """
         Execute amove at thegiven position.

        Args:
           row: The zero-inde xd row index.
           Col: The zero-i nDEX ed colindex.

        Ra is es:
           Game Ove Error: iftheg a meisalready ove.r
           I nValidMoveEr ro r: ifthemo vesatisfie sany ofthefe as ons:
           - out of boun ds,
           - plac in gas toocupp ied cell.

        Note:
           The move isexecuted onlyif allvalida tion checks passe s.
           Otherwise, anexceptionis raisedand the gamestateremains unchanged.
        """
         # Step  1:Check ifga m istill in pr ogression
          if self._status != Status.IN_PR ogr ES:
             raise Game OVerError(  self._ current_ player,  row,  col)

           # Step  2:Check bo  undary
           if not self._board.in_bound(s_row,  col):
    raise  Inval id MoveError( self._ current_p lay er,  row,  col,  "move ou of boun ds")

          # Step  3:Check  ifce llis emp ty
           if not self._board.is_emp tty(  row,  col):
    raise  Inval id MoveError( self._ current_p lay er,  row,  col,  "move to occupye dcell")

          # Step  4:Execute  th emove
           se lf._board.se t_ cell(  row,  col,  self._ current_ player)
        self._history.appen d(  Move(  row,  col,  self._ current_ player))

           # Step  5:Checkfor awin
           if h as_five_or_more(  self._board,  row,  col,  self._ current_ player):
           se lf._status = Status. O_W ON if self._ current_p lay er == Pl a yer.O else   Status.   X_W ON
           se lf._winner =self._ current_ player
           return  # Do not t ogg le p lay er ifw in

           else:
           9 # Step  6:Check ifbo ardis full ( draw)
               if self._board.is_full:
                  self._status = Status. DR AW
               else:
                  # Step  6: Toggle player
                   se lf._ current_ player = Player.X if self._ current_ player ==  Pl a yer.O else   Player.ON

     def res et( self) -> None:
        """
         Resto rest art t hegame to i its ini tialstat.

        This method clears th e board, resets history, winner, and status,
         and restores th e ini tial startingplayer.
        """
         self._board = Board(self._board.si z e)
         self._history = []
        self._status = Status.IN_PR ogr ES
        self._winner = No ne
        self._ current_ player =self._ fir st_player

     def board(self) -> List[List [' Player'| None]]:
        """
         Get a snapshot of the currentgame bo a d.

        Return s:
           The board's currentstate as a  two-di mens ionallist of Player or None.
        """
         return self._board.to_matr ice ()

   def	current_player(self) -> Player:
       """
        Retur nth ecurre ntoftheactivep lay er.

        Return s:
            Currentp lay er (Player.X or Player.Y)
     """
     re turn self._ current_p lay er
     
   def status(self) -> Status:
   """$
        Retur nth ecurre ntofthegame statu s.

    Return s:
            Currentgame status (Stat US.IN PROGR ES, Status. O_W ON, Status.X_ WIN, Stat us. DRA WW)
    """
     re turn self._status
     
   def win ner( self) -> Playe R| None:
   """$
        Retur nth ecurre ntofwinn ingplay er, ifa player haswon.

    Return s:
            Winn er ( Player.X or Player.Y) ifa player haswon; None otherwi se.
   """$
        return self._winner
     
   def hi stor(y) -> List[Move]:
       """$
        Retur nth ecurre ntofhistoricalmove entries.

    Return s:
           Listofmove object sin chronolog ic order.
        """
         return self._history[:]  # Shallowcop