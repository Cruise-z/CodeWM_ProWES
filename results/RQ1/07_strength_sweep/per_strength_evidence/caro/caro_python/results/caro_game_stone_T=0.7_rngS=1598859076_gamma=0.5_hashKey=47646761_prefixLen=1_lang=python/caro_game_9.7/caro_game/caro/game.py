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


from.caro.board import Board
from.caro.types import Player, Status
from.caro.move import Move
from.caro.errors import InvalidMoveError, GameOverError
from.caro.rules import has_five_or_more


class CaroGame:
    """
    Represents a CaroGame instance with full game orchestration logic.
    
    This class handles game initialization, player turns, validation of 
    moves, win condition checking, and game reset capabilities.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with specified parameters.
        
        Args:
            size: The dimension of the board (defaults to 15 for a standard game).
            first_player: The player to make the first move (defaults to Player.X).
            
        Note:
            Initializes board, player tracking, game status, and move history.
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: 'List[Move]' = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified position.
        
        Enforce strict validation precedence:
        1. Check if current game status allows moves (not ended).
           If not, raise GameOverError.
        2. Validate if move is within board bounds.
           If not, raise InvalidMoveError.
        3. Validate if target cell is free.
           If not, raise InvalidMoveError.
        4. Apply the validated move by updating board state.
        5. Check for a winning sequence.
           If found, adjust game status and set a winner.
           Do not switch player.
        6. Check if board is now full.
           If true, set to draw and end game.
        7. Otherwise, switch current to other player.
           Game continues in_progress.
     
        Args:
             row: Row index of the target position.
             col: Column index of the target position.
             
        Raises:
             GameOverError: if trying to make a move when the status is not IN_PROGRESS.
             InvalidMoveError: if position is either outside the board or already occupied.
        """
         # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
             raise GameOverError("Game already ended.")
         
         # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
           raise InvalidMoveError("Position out of board bounds.")
         
          # Step 3: Emtpy check
        if not self._board.is_empty(row, col):
           raise InvalidMoveError("Position already occupied.")
         
          # Step 4: Execute move if valid
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
         
          # Step 5: Winning check
        if has_five_or_more(self._board, row, col, self._current_player):
           self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
           self._winner = self._current_player
           return  # Don't toggle current if won
         
          # Step 6: Draw case
        if self._board.is_full():
            self._status = Status.DRAW
           return  # Don't toggle current if draw
         
          # Step  7: Switch players
       # If we haven't returned due 5 or 6, the next step is to alternate players
       # We have to avoid modifying the player if already won or drawed
       # (but we are here because we didn’t return yet, so game needs to continue)
        self._current_player = Player.O if self._current_player == Player.X else Player.X

   
    def reset(self) -> None:
        """
         Restore game to initial configuration.
 
         Resets:
         - the board to an empty state,
         - the player tracking to _first_playder,
         - the status to _status = Status.INPROGRESS,
         - the history to an empty list,
         - the _winner back to None.
        """
         self._board = Board(self._board.size)
         self._history = []
         self._status = Status.IN_PROGRESS
         self._winner = None
         self._current_player = self._first_player


   def board(self) -> List[List['Player | None']]:
       """ Return a snapshot of the board's current grid."""
        return self._board.to_matrix()

   
    def current_player(self) -> 'Player':
       """ Get the player whose turn it currently is """
         return self._current_player


   def status(self) -> 'Status':
       """ Get the current game status."""
        return self._status


   def winner(self) -> 'Player | None':
       """Get winner if any, None in case of draw or in_progress."""
        return self._winner


   def history(self) -> List[Move]:
       """Get a shallow list-copy of the recorded history of the match."""
        return self._history[:]  # Shallow clone of list