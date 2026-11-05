"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine coordinating game state transitions, move validation, and win detection."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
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

        # On success: board.set_cell(row, col, _current_player),
        # append Move(row, col, _current_player) to history;
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Call rules.has_five_or_more; if True, set status to X_WON/O_WON accordingly,
        # set _winner, and do not toggle player. Else, if board.is_full():
        # set status to DRAW; else toggle _current_player and leave status IN_PROGRESS.
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player after win
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next move
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Return a snapshot of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player who is currently making a move."""
        return self._current_player

    def status(self) -> Status:
        """Return the current game status."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the winning player, or None if the game is ongoing or drawn."""
        return self._winner

    def history(self) -> List[Move]:
        """Return a shallow copy of the move history."""
        return self._history[:]