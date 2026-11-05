"""Orchestration engine for the Caro game.

This module implements the core CaroGame class responsible for managing
the game state, enforcing move rules, and coordinating win/draw detections.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for managing Caro game state and logic."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.

        Args:
            size (int): The dimension of the square board (size x size). Defaults to 15.
            first_player (Player): The player starting first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified position.

        The method enforces validation precedence:
        1. First checks if the game status permits moves; raises GameOverError if not.
        2. Then verifies board boundaries; raises InvalidMoveError if off-board.
        3. Finally ensures cell is vacant; raises InvalidMoveError if occupied.

        On successful execution:
        - Places a stone at (row, col) for the current player
        - Records move history
        - Checks win condition; if satisfied, sets appropriate status/winner
        - If no win and board not full, toggles player; otherwise leaves player
        - If board full and no win, sets DRAW status

        Args:
            row (int): The row index where the stone is to be placed
            col (int): The column index where the stone is to be placed

        Raises:
            GameOverError: If attempting to move when status is not IN_PROGRESS
            InvalidMoveError: If the specified position is not in-boundary or occupied
        """
        # Check if move is allowed
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate if cell is vacant
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        
        # Register move history
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition after placing the stone
        win_condition = has_five_or_more(self._board, row, col, self._current_player)
        
        if win_condition:
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:  
            # Toggle player for the next turn if still IN_PROGRESS
            if self._current_player == Player.X:
                self._current_player = Player.O  
            else:  
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        Resets the board to empty state with all cells set to None,
        clears history, resets winner to None and current player
        to the first starting player, sets game status as IN_PROGRESS
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None 
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a matrix copy of the current board's state.

        Provides read access to the current board layout without affecting
        underlying game mechanics.

        Returns:
            The current board represented as list of list of players or Nones 
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return player that is currently active.

        Provides read access to the current player for decision making.

        Returns:
            The current player (Player.X or Player.O)
        """
        return self._current_player
    
    def status(self) -> Status:  
        """
        Return the current game status.

        Provides read access to the overall state of the match.

        Returns:
            The current match status (e.g. IN_PROGRESS, DRAW or WIN statuses)    
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return winner if any; None if still ongoing draw or not resolved

        Provides read access to the winning player when applicable
        
        Return:
            The victorious team Player(X or O), else none if still ongoing 
             or game resulted with draw
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow copy of the history.

        Allows inspection of the recorded moves without modifying the history.

        Return:
            The recorded game moves list, as per Move definition
        """
        return self._history[:]