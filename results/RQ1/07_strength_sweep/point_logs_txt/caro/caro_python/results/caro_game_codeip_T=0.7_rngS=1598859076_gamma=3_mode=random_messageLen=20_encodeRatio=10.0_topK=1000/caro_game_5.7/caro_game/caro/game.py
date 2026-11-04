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
        """Initialize a Caro game with given parameters.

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
        """Execute a move at the specified coordinates.

        Args:
            row: The row index where the move is attempted.
            col: The column index where the move is attempted.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or to an occupied position.
        """
        # 1) If status != IN_PROGRESS: raise GameOverError before any other check;
        #    history/state unchanged
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) If not board.in_bounds(row, col): raise InvalidMoveError
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) If not board.is_empty(row, col): raise InvalidMoveError
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player when game ends
            return

        # No win: check for draw or toggle player
        if self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next move
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset game to initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the current board."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it is."""
        return self._current_player

    def status(self) -> Status:
        """Return the current game status."""
        return self._status

    def winner(self) -> Player | None:
        """Return the winning player, or None if the game is in progress or drawn."""
        return self._winner

    def history(self) -> List[Move]:
        """Return the move history."""
        return self._history[:]  # Return shallow copy to avoid mutation