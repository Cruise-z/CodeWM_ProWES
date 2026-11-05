"""
Game engine for the Caro (Five-in-a-Row) game.
This module orchestrates the game state, moves, validation, and win detection.
"""

from typing import List, Optional

from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the game state and game mechanics for Caro."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board (default 15).
            first_player: The player to start the game (default Player.X).
            
        Raises:
            ValueError: If size is less than 1.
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
        
        Args:
            row: The row index where the player wants to place a stone.
            col: The column index where the player wants to place a stone.
            
        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if move is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player, since game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not toggle player, since game is over
            return

        # Game continues: toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game state to initial conditions.
        Clears the board, resets game history and winner status, 
        and sets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """
        Get a deep copy of the current board state.
        
        Returns:
            A 2D list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Get the winner of the game, if applicable.
        
        Returns:
            The winning player (Player.X or Player.O), or None if no winner exists.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get a shallow copy of the game history.
        
        Returns:
            A list of Move objects representing the game's history.
        """
        return self._history.copy()