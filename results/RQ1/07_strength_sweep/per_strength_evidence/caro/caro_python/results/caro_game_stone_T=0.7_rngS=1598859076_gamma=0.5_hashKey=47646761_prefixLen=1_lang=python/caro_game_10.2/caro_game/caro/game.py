"""
CaroGame engine implementing game orchestration and rule enforcement.

This module contains the CaroGame class which orchestrates moves, enforces
rules, tracks game state, and manages player turns. It interacts with
domain entities like Board, Move, Player, and Status, and utilizes 
pure rule functions from rules.py.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Represents a CaroGame instance with board management, player turns,
    and game status tracking.
    
    This class is the primary interface for playing the CaroGame. It handles:
      - Initializing the board
      - Managing current and starting players
      - Executing moves with proper validation
      - Detecting win conditions and draws
      - Tracking game history
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size (int): Dimensions of the board (defaults to 15 for a standard game).
            first_player (Player): Who plays first, defaults to Player.X.
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: 'List[Move]' = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.

        Enforce strict validation precedence:
          1. Check if current game status allows moves (not ended)
          2. Check if move is within board bounds
          3. Check if target cell is available
          
        If move is valid:
          - Updates the board
          - Stores the Move in the history
          - Checks for a winning pattern
          - Updates game status accordingly
          - Switches player turn unless game has finished

        Args:
             row (int): Row index of the target cell.
             col (int): Column index of the target cell.

        Raises:
             GameOverError: if trying to play on an already finished game.
             InvalidMoveError: if move is Out-of-bound or on an already occupied cell.
        """
        # Step 1: Game over?
        if self._status != Status.IN_PROGRESS:
           raise GameOverError("cannot play on a completed game")
        
        # Step 2: Is move in bounds?
        if not self._board.in_bounds(row, col):
           raise InvalidMoveError("move coordinates out of board bounds")
        
        # Step 3: Is target cell occupied?            
        if not self._board.is_empty(row, col):
           raise InvalidMoveError("cell already occupied")
        
        # Perform the legal play
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
    
        # Evaluate Win or draw condition
        if has_five_or_more(self._board, row, col, self._current_player):
           win_state = Status.X_WON if self._current_player == Player.X else Status.O_WON
           self._status = win_state
           self._winner = self._current_player
           return  # Do NOT switch player after game end
    
        # If board is now full, it's a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
    
        # Continue playing, switch player
        self._current_player = Player.X if self._current_player == Player.O else Player.O

    def reset(self) -> None:
        """
         Restore game to initial pristine conditions.

        Resets:
           - Game board to an empty state
           - Clear move history
           - Set status back to 'IN PROGRESS'
           - Set current and starting players to original
           - Clear the recorded winner
       """  
        self._board = Board(self._board.size)
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._current_player = self._first_player


    def board(self) -> List[List['Player | None']]:
       """"
         Get a snapshot of the current game board.

        Return:
             A deep-copy of the internal grid representation.
        """
       return self._board.to_matrix()

    def current_player(self) -> 'Player':
       """"
         Get the player whose turn it currently is.

        Return:
             the Player whose mark will be placed upon the next play.
        """
       return self._current_player


    def status(self) -> 'Status':
       """"
         Get the current game status.

        Return:
             the current game status (inprogress, win, loss,draw).
       """   
       return self._status


    def winner(self) -> 'Player | None':
       """"
         Get the player identified as winner (if game has finished with win) .

         Returns:
             the Player who caused the win, or None if not applicable.
        """
       return self._winner


    def history(self) -> List[Move]:
       """"
         Get the complete list or a shallow view of the recorded game play.

        Return:
             A copy of the internal move history list.
        """
       return self._history[:]  # Shallow defensive clone