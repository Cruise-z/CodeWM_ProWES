"""Engine implementation for the Caro game logic.

This module implements the CaroGame class which orchestrates game
state transitions, validation, and win detection. The class manages
turns, validates moves in strict order, and maintains game history.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing board state, turn management, and win conditions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (defaults to 15 for standard game).
            first_player: Player to start the game (defaults to X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified coordinates.

        Args:
            row: Target row coordinate.
            col: Target column coordinate.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Validate pre-move game state
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended.")

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Invalid move at ({row}, {col}): out of bounds for a {self._board.size}x{self._board.size} board.")

        # Validate board occupancy
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Invalid move at ({row}, {col}): cell is already occupied.")

        # Execute move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle _current_player as game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues - switch player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state with fresh board and empty history."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get current board state as a matrix.

        Returns:
            A snapshot of the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            One of Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if the game has ended in win.

        Returns:
            Winning Player (Player.X or Player.O), or None if the
            game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get move history.

        Returns:
            A shallow copy of the list of moves (history) made in this game.
        """
        return self._history[:]