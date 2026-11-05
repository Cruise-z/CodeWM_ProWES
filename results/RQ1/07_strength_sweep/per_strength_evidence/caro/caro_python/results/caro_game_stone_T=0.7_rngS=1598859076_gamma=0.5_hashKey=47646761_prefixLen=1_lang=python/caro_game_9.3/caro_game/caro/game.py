"""
Orchestrator for the CaroGame engine.

This module contains the CaroGame class which coordinates the gameplay,
including move validation,Turn management, win detection, and game reset.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from.caro.board import Board
    from.caro.types import Player, Status
    from.caro.move import Move
    from.caro.errors import InvalidMoveError, GameOverError
    
from.caro.types import Player, Status
from.caro.errors import InvalidMoveError, GameOverError
from.caro.rules import has_five_or_more


class CaroGame:
    """
    Represents a CaroGame instance with board management and game control.
    
    This class handles game orchestration including:
        - Managing board state and turns
        - Enforcing validation precedence
        - Detecting win conditions
        - Handling resets
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.
        
        Args:
            size (int): Dimensions of the square board. Defaults to 15.
            first_player (Player): Who plays first. Defaults to Player.X.
        """
        self._board: 'Board' = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified position.
        
        Enforce strict validation precedence:
        1) If current status is not IN_PROGRESS, raise GameOverError
           (before any other checks)
        2) Validate in_bounds; raise InvalidMoveError if not
        3) Validate is_empty; raise InvalidMoveError if not
           
        On success:
        - Set the cell on the board
        - Append a Move to _history
        - Call rules has_five_or_more to check for a winning configuration
          * If True: set _status to win condition, set _winner, player does not switch
          * If False:
             - if board.is_full, set _status to DRAW
             - else, switch _current_player and keep IN_PROGRESS

        Args:
              row (int): Row index for move.
              col (int): Column index for move.

        Raises:
              InvalidMoveError: On out of Bounds or Cell Occupancy
              GameOverError: On attempt during ended game
          """  
        # Step 1: Game over validation (preempt all others)
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Game already finished")

        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
           raise InvalidMoveError("Position out of board bounds")

        # Step 3: Emptiness validation
        if not self._board.is_empty(row, col):
           raise InvalidMoveError("Position already occupied")
        
        # On valid move, proceed with execution
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Win check
        if has_five_or_more(self._board, row, col, self._current_player):
           win_condition = Status.X_WON if self._current_player == Player.X else Status.O_WON
           self._status = win_condition
           self._winner = self._current_player
           return  # Do not switch player after win
    
         # Not won, so check for a draw
         if self._board.is_full():
             self._status = Status.DRAW
             return
         
          # Continue playing - no win, not draw, so switch player
          # This must be last because we want to avoid altering player
          # if earlier logic already set a winner
         	self._current_player = Player.O if self._current_player == Player.X else Player.X

     def reset(self) -> None:
         """Resets the board to initial configuration and clears game stats"""
         self._board = Board(self._board.size)
         self._history = []
         self._status = Status.IN_PROGRESS
         self._winner = None
	 self._current_player = self._first_player


   def	board(self) -> List[List['Player | None']]:
       """Get a snapshot of the current game board as a nested list"""   
       return self._board.to_matrix()

    def	current_player(self) -> Player:
        """Get current active playesr"""
	return	self._current_player  

     def	status(self) -> Status:
         """Get current game status."""
     	return	self._status

     def	winner(self) -> "Player | None":
         """Get winner if any, None otherwies"""
	return	self._winner 

     def.history(self) -> List[Move]:
      """Get a shallow listcopy of the history of moved"""   
	return	self._history[:]  # Shallow clone to prevent external modification