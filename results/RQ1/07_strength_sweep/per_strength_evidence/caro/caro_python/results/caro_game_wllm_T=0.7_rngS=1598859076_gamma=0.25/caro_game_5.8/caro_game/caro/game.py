"""
Game engine for the Caro (Five-in-a-row) game.
This module orchestrates game state transitions, move validation,
and win/draw detection according to the game's rules.
"""

from typing import List, Optional, Self

from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the game state for a Caro (Five-in-a-row) match.
    
    This class implements the game's core logic including move validation,
    turn handling, win/draw detection, and game state management.
    """

    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board (default 15).
            first_player: The player to start the game (default X).
            
        Raises:
            ValueError: If the board size is less than 1.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """Process a move by the current player at the specified location.
        
        Applies the game's validation rules in strict precedence:
        1. First, check if the game is already over. If so, raise GameOverError.
        2. Then ensure position is within board bounds.
        3. Then ensure position is unoccupied.
        4. Then make the actual move, update history and game state.
        
        Raises:
            GameOverError: When attempting to make a move after game completion.
            InvalidMoveError: When move position does not meet legal criteria.
        """
        # Check: Is game over?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Check: Is coordinate in bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Check: Is coordinate occupied?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check: Did this make a winner?
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status and winner
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT switch players since game is over
            
        else:
            # Check: Is board full?
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue to next player, still in progress
                self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()
    
    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.
        
        Returns:
            A new 2D list containing current board state for safe inspection.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """Get the player whose turn it currently is."""
        return self._current_player
    
    def status(self) -> Status:
        """Get the current status of the game."""
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Get the player who won the game.
        
        Returns:
            The Player who won, or None if still in progress or drawn.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Get the history of moves made in the game so far.
        
        Returns:
            A list of Move objects in chronological order.
        """
        return self._history[:]