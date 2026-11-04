"""Orchestration engine for the Caro game.

This module implements the CaroGame class which manages the game state,
validates moves, handles turns, detects wins/draws, and maintains game history.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main game engine for Caro (Gomoku) gameplay.

    Manages game state transitions, validates moves according to specific precedence,
    handles turn management, and detects win/draw conditions.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size: The dimension of the square board (default 15)
            first_player: The player who starts the game (default Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validates the move according to strict precedence:
        1. If game is not in progress, raise GameOverError
        2. If coordinates are out of bounds, raise InvalidMoveError
        3. If cell is occupied, raise InvalidMoveError
        4. Otherwise, play the move and update game state

        Args:
            row: The row index where the move is made
            col: The column index where the move is made

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is invalid (out of bounds or occupied)
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed - make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        # Check for draw
        elif self._board.is_full():
            self._status = Status.DRAW
        # Continue game - toggle player
        else:
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Clears the board, history, resets status to IN_PROGRESS,
        and restores the first player as current player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a 2D list
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game was won.

        Returns:
            The winning player (Player.X or Player.O) if game was won,
            None otherwise
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list
        """
        return self._history.copy()