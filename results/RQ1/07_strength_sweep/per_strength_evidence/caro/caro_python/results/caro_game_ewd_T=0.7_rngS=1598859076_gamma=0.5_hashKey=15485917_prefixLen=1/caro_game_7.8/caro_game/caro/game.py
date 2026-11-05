"""Orchestration engine for the Caro game.

This module implements the core CaroGame class responsible for managing
the game state, enforcing move rules, and coordinating win/draw detection.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing game state and move processing."""
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (must be >= 1). Defaults to 15.
            first_player: The player starting first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move by the current player at the given position.

        The method follows strict validation precedence:
        1. Check if game is already over -> raise GameOverError if True
        2. Check if move is within board boundaries -> InvalidMoveError if False
        3. Check if cell is empty -> InvalidMoveError if False
        4. All validations passed => execute the move:
            - Place stone
            - Append move to history
            - Check for win condition (5 or more in a line) -> set winner and update status
            - If no win and board not full -> toggle player
            - If no win and board full -> set status DRAW
        
        Args:
            row: The row index where the stone is to be placed
            col: The column index where the stone is to be placed

        Raises:
            GameOverError: If the game status is not IN_PROGRESS
            InvalidMoveError: If the coordinates are invalid or the cell isn't empty
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # 2. Check if move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # 4. All validations passed => execute the move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win condition (5 or more in a line)  
        win_condition = has_five_or_more(self._board, row, col, self._current_player)
        
        if win_condition:
            # Set winner and update status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:  
                self._status = Status.O_WON
            
            self._winner = self._current_player
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:  
            # Continue playing - next move by the other player
            if self._current_player == Player.X:
                self._current_player = Player.O  
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.
        
        Resets the board to empty state with all cells set to None,
        clears history, resets winner to None and current player
        back to the first player. Also resets game status.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player."""
        return self._current_player
    
    def status(self) -> Status:  
        """Get the current game status."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, None if still in progress or game drawn.""" 
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made so far."""
        return self._history[:]