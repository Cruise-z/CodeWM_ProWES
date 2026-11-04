"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state,
handles move validation, turn management, win/draw detection, and history tracking.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.
    
    This class manages the game state, handles moves, enforces validation
    rules, and determines win/draw conditions according to Caro game rules.
    
    Attributes:
        _board (Board): The game board.
        _current_player (Player): The player whose turn it currently is.
        _first_player (Player): The player who started the game.
        _status (Status): The current status of the game.
        _winner (Player | None): The winner if the game has ended in a win, else None.
        _history (List[Move]): A record of all moves made during the game.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game.
        
        Args:
            size (int): The size of the board (default 15).
            first_player (Player): The player who goes first (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []
        
    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.
        
        This method handles the complete game logic for making a move:
        - Validates game state (must be IN_PROGRESS)
        - Checks board boundaries
        - Checks if cell is empty
        
        If valid, places the stone, updates the board, and determines
        if the move resulted in a win or draw.
        
        Args:
            row (int): The row coordinate of the move.
            col (int): The column coordinate of the move.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # 1) Early exit if game is over - GameOverError must come before any other checks
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
            
        # 2) Bounds checking
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
            
        # 3) Occupancy checking
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
            
        # Proceed with the move - update the board
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check if this move resulted in a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't toggle player as game has ended
            return
            
        # If no win, check if board is full (draw condition)
        if self._board.is_full():
            self._status = Status.DRAW
            return
            
        # If nothing special happens, toggle current player
        # and leave the status as IN_PROGRESS
        self._current_player = Player.O if self._current_player == Player.X else Player.X
        
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This method clears the board, resets history, and restores the 
        initial conditions of the game.
        """
        # Recreate the board to reset all cells to None
        self._board = Board(self._board.size)
        
        # Reset state to initial conditions
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()
        
    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.
        
        Returns:
            List[List[Optional[Player]]]: A deep copy of the board grid.
        """
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            Player: The current active player.
        """
        return self._current_player
        
    def status(self) -> Status:
        """Get the current status of the game.
        
        Returns:
            Status: The current game state.
        """
        return self._status
        
    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.
        
        Returns:
            Player | None: The winning player if the game ended in a win, else None.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """Get the list of all moves made during the game.
        
        Returns:
            List[Move]: A shallow copy of the move history.
        """
        # Return a copy of history so external code cannot accidentally mutate internal state
        return self._history.copy()