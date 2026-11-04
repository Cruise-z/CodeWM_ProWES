"""Orchestration engine for the Caro game."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine that orchestrates game flow, validation, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate move cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check if the move results in a win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle the player since the game has ended

        # If the game is not won, check for draw or toggle player
        elif self._board.is_full():
            self._status = Status.DRAW

        # If game is still in progress
        else:
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the board matrix."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player who is currently making a move."""
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game."""
        return self._status

    def winner(self) -> Player | None:
        """Return the winning player, if any."""
        return self._winner

    def history(self) -> List[Move]:
        """Return a shallow copy of the move history."""
        return self._history.copy()