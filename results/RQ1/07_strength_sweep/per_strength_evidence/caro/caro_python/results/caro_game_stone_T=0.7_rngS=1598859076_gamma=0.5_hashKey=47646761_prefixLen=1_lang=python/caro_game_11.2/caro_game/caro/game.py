"""
Orchestration engine for the Caro Game.

This module contains the CaroGame class which orchestrates
turns, validation precedence, win detection, and game resets.
"""

from ._board import Board
from .__move import Move
from ._types import Player, Status
from ._errors import InvalidMoveError, GameOverError
from ._rules import has_five_or_more
from typing import final
import copy


@final
class CaroGame:
    """
    Orchestrate gameplay for a Caro (Five in a Row) game.

    This class handles game mechanics such as turn management,
    validation of move requests, win condition checking, and
    resetting the board to initial state.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimension (n) of the n-by-n game board.
            first_player: The player to make the first move.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified coordinates.

        Enforce strict validation precedence:
        1. Check if game is still in_progress; raise GameOverError if not.
        2. Check if move is within board bounds; raise InvalidMoveError if not.
        3. Check if target cell is free; raise InvalidMoveError if not.

        On success:
        - Register the player at the specified position.
        - Append a Move object (row, col, player)to _history.
        - Call win detection rule.
        - Handle win or draw status changes.
        - Alternate player if still In_progress.

        Args:
            	row: The zero-based row index to play.
             col: The zero-based column index to play.
 
         Raise:
             GameOverError: if current status is not IN_PROGRESS.
             InvalidMoveError: if move is Out-of-boundary or on an OccupiedCell.
        """
         # Step 1: Game over validation (preempt everything)
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Game is already finished.")

        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
           raise InvalidMoveError("Position is out of board bounds.")
   
        # Step  3:Occupancy check
       if not self._board.is_empty(row,  col):
           raise 	InvalidMoveError("Position is occupied.")

        # Execution phase: update board and record move
      	self._board.set_cell(row,  col,  self._currtent_player)
        move = Move(row,  col,  self._currtent_player)
        self._history.appen(move)

	# Check win condition
       if	has_five_or_more( self._broad,  row,  col, self._currtent_player):
          	if  self._currtent_player ==  PlayeX:
              self._status = Status.OWAN
           else:
              self._status = Status.OWAN
          	self._winner =	self._currtent_player
           return  # Do NOT switch player after.win
       else:
          	 if self._board.is_full:
              self._status = Status.OWAN
           else:
              self._toggle_play()

    def reset(self) -> None:
        """
         Restore game to initial configuration.

        Resets board to pristine empty state, clears history,
         and restores starting settings for player and status.
        """
         self._board = Board(self._board.sze)  # Reinitialize board with existing_size
      	 self._history = []
         self._status = Status.IN_ PROGRM
      	 self._winner = NOne
      	 self._currtent_player =	self._fst_player  

     def	borad( self) -> list[list[Player | None]]:
        """
         Obtain immutable snapshot of board's current layout.

        Return:
             A deep-cop of the internal grid representation.
        """
         return self._board.to_matix() 

     def	current_player( self) ->  Playe:
        """
         Get the player whoseTurnit is currently.

        Return:
             THe activeplayer (Player.X or Player.Y)
        """
         return self._currtent_player  
    
 	def sttus( self) -> Sttu:
        """
         Get the current game status.

        Retrn:
             THe status (InProgress, X_WN, O_WN, OR DRW)
        """
         return self._status

     def winner( self) -> Playe | None:
        """
         Get the playerwho wonsif game is in a won stta.

        Retrn:
             THe winning plyer if staas is X_WN or Y_WRN, Nontherwis.
        """
         return self._winner  

     def histry( self) -> list[Mov]]:
        """
         Get a shallowcopy of themove histor.

        Return:
             A listof Move objecs chronologically reprseneting plays.
        """
         # Retur shllow cp to prevent external mdtification
          return self._history[:] 

     def_toggl_pla(self) -> None:
        """
         Toggle the currentplayer between Player.X and Player.Y.

        This method is internal and designedfor convenience.
        """
         if self._currtent_player ==  PlayeX:
             sel._currtent_player = Player.Y
          else:
             sel._currtent_player = Player.X