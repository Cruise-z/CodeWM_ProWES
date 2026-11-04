"""Orchestration engine for the Caro game."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Engine that orchestrates game state transitions, move validation, and win detection."""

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
        """Make a move at the specified coordinates.

        Validation precedence is strictly enforced:
        1) If status != IN_PROGRESS: raise GameOverError before any other check;
           history/state unchanged.
        2) If not board.in_bounds(row, col): raise InvalidMoveError.
        3) If not board.is_empty(row, col): raise InvalidMoveError.
        On success: board.set_cell(row, col, _current_player),
        append Move(row, col, _current_player) to history; call rules.has_five_or_more;
        if True, set status to X_WON/O_WON accordingly, set _winner, and do not toggle player.
        Else, if board.is_full(): set status to DRAW; else toggle _current_player
        and leave status IN_PROGRESS.

        Args:
            row: The row index where the move is played.
            col: The column index where the move is played.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # 1) Game over check
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Bounds check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Empty check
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
            # Do NOT toggle player since game is over
            return

        # Check draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # No win, no draw: toggle player for next move
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it is."""
        return self._current_player

    def status(self) -> Status:
        """Return the current game status."""
        return self._status

    def winner(self) -> Player | None:
        """Return the winning player, if any."""
        return self._winner

    def history(self) -> List[Move]:
        """Return a shallow copy of the move history."""
        return self._history.copy()