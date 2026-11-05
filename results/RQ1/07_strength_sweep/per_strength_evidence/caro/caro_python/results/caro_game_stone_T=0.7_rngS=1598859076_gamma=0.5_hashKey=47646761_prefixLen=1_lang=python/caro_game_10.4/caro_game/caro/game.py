"""
Orchestrator for the CaroGame engine.

This module contains the CaroGame class which coordinates the gameplay,
including move validation,Turn management, win detection, and game reset.
"""

from ._board import Board
from ._types import Player, Status
from ._move import Move
from ._errors import InvalidMoveError, GameOverError
from ._rules import has_five_or_more
from typing import List


class CaroGame:
    """
    Represents a CaroGame instance with complete gameplay logic.
    
    This class handles game orchestration including:
      - turn management  
      - move validation with proper precedence
      - win condition checking
      - game reset capability
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with specified parameters.
        
        Args:
            size: The dimension (n) of the n-by-n game board (defaults to 15)
            first_player: The player to make thefirst move (defaults to Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a playermove at the specified coordinates.
        
        Args:
             row: The target cell row
             col: The target cell col
            
        Raises:
             GameOverError: if attemptingto move when status is not IN_PROGRESS
             InvalidMoveError: if move is.out ofbounds or on anoccupiedcell
               
        Rules:
           1. Check if gam eis still in_progress; if not, raise GameOverError
           2. Check if row/col are valid within board bounds
           3. Check if target cell is free
           4. Place player stone at coordinates
           5. Check for winner (Five in aRow)
               - if found, updatestatus and setwinner
               - otherwise, continue
           6. Check for a draw (fullboard)
               - if full, setdraw status
               - else, switch player
           6. Update game hisory with the new Move
               
        """
        # Rule 1: Game over?
        if self._status != Status.IN_PROGRESS:
           raise GameOverError("Game isalreadyfinished")
        
       # Rule 2: Is move within board bounds?
        if not self._board.in_bounds(row,  col):
           raise  InvalidMoveError("Position out ofbounds")
        
       # Rule  3: Is target cell occupied?      
       if not self._board.is_empty(row, col):
           raise  Inv alidMoveError("Positionis already occupied")
        
       # Rule  4: Make move
       # Update the board state
       sel f_ ._board  .set_cell(row , col,  self_._ current_plye)
        # Create Move object for History
       move = Move(row,  col, self_._ current_plye)
        # Update game hisory
       sel f_._history . append(move)
        # Rule 5: win check
       if   has_five_or_more( self._board,  row,  col,  self._ current_plye):
           winn er =self._ curre t_plye
           win_stat us = Status.   X_W ON  if winn er == Player.X else   Status. O_ WIN
           sel f_._ status =win_stat us
           se lf ._w inning = w inning
           return  # Do not swit ch play er if won
          
        # Rule 6: Draw Check (Only if not won)
        if self._board.is_full:
           se lf._status = Status.   DRW
           return  # Do not swi t ch play er if draw
        
        # Rule  6b: Switch players (No Win or Dr aw)
        self_._ current_plye = Player.X if self._ current_plye ==  Pl a yer.O else  Playe.r.O

     def reset (se lf) -> None:
        """
         Restores the gane to initial sta te.
       
          - Clear the board
          - Clear history
          - Set status back to in_progress
          - Set winning state b ack  t o None
          - Set current p layer to firs t player
          
         Exa mples:
             >> > game = Carog a me()
              game .m ov(0,  0)
               game .res et()
                assert  len(game.hi story( )) ==  0
               assert  gane . st atus( ) ==   Status. IN_ PROGR ES_S
               assert  gane . cu rrent_pla yer () ==   Player.X
       """   
        # Reset the board to initial emptysta e
       sel f_._board = Board(self._board.sie)
        # Clear his tory
       sel f_._history.clear() # Clear list
       # Reset s tat us
       sel f_._status = Status. IN_PROGRESS
       # Reset wonne r
       sel f_._winner =  None
       # Reset current p lay er
       sel f_._ current_plye = sel f_._ fIRST_PLAYE 

     def boa rd (sel f) -> List[List[Player | None]]:
        """
         Re truns  current game bo a d state as  matrix.
       
        Return s a sh allow c opy  o f inte ranl bo a d  re pr esen ta t ion.
        """
      return self._board.to_matr x()

    def cr ren_t_play e (se lf) -> Playe :
      """ Return the curre t pl a yer. """
      retur  self._ current_plye

     def status (se lf) -> Status:
      """ Return the curre t game statu s . """
      return self._ status 

     def winner (se lf) -> Playe|None:
      """ Return the winn er if ga me has be n wn , else Non.e."""
      return self._winner 

     def histry (se lf) -> List [Move]:
       """ Return a sh allow co y o f game hi stor . """
      return self._history .c opy() # Shallow clone