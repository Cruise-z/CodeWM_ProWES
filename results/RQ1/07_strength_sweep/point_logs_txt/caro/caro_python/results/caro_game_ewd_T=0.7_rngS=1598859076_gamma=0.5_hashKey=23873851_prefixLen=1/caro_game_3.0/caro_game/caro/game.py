"""Orchestration engine for the Caro game.

This module implements the CaroGame class which manages the game state,
validates moves, handles turns, detects wins/draws, and maintains game history.
"""

from typing import List, Optional, cast
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main engine class for the Caro game implementation.
    
    Orchestrates game state management, move validation, turn handling,
    win/draw detection, and history tracking.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame instance.
        
        Args:
            size: The dimension of the square board (default is 15).
            first_player: The player who starts the game (default is Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.
        
        Validates the move according to game rules and updates the game state.
        Raises exceptions if the move is invalid or the game is over.
        
        Args:
            row: The row index where the move is to be made.
            col: The column index where the move is to be made.
            
        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # 1) Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # 2) Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player - winner keeps playing
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game; toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        Clears the board, resets history, winner, and status to default values.
        Restores the starting player to the original first player.
        """
        # Reinitialize board to clear any previous state
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.
        
        Returns:
            A deep copy of the current board grid as a 2D list.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The Player who should make the next move.
        """
        return self._current_player
    
    def status(self) -> Status:
        """Get the current game status.
        
        Returns:
            The current Status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has been won.
        
        Returns:
            The Player who won the game, or None if the game is still in progress
            or has ended in a draw.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Get the complete move history of the game.
        
        Returns:
            A shallow copy of the list of all Moves made in the game so far.
        """
        # Return a shallow copy to prevent external mutation
        return self._history[:]