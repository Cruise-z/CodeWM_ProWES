"""Orchestration engine for the Caro game."""

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Orchestrates the Caro game state and rules.

    This engine manages board updates, move validation, win/draw detection, and
    maintains the current game state (players, status, history).
    """

    __slots__ = (
        "_board",
        "_current_player",
        "_first_player",
        "_status",
        "_winner",
        "_history",
    )

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The number of rows/columns of the square board. Default is 15.
            first_player: The player to start the game. Default is Player.X.
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the given position.

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game has ended
            return

        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player since it's still in progress
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board._size)  # pylint: disable=protected-access
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current active player."""
        return self._current_player

    def status(self) -> Status:
        """Get the current game status."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended with a win."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history."""
        return self._history.copy()