"""Orchestration layer for Caro game."""

from typing import List, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Main engine for Caro game.

    This class orchestrates the game state and validates moves according to
    established rules. It maintains the current board, tracks the current player,
    and manages game lifecycle (starting, making moves, resetting).

    Attributes:
        _board: The game board representation.
        _current_player: The player whose turn it is.
        _first_player: The player who started the current game.
        _status: Current state of the game.
        _winner: The winning player, if any.
        _history: Sequence of all moves made in the current game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board, must be >= 1. Defaults to 15.
            first_player: The player to make the first move. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move on the board at the specified coordinates.

        Args:
            row: The row index of the intended move.
            col: The column index of the intended move.

        Raises:
            GameOverError: if the current game has already ended.
            InvalidMoveError: if the specified coordinates are out of bounds
                or if the specified cell is occupied during an in-progress game.
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not change _current_player on win
            return

        if self._board.is_full():
            self._status = Status.DRAW
            return

        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the current game to initial conditions."""
        self._board = Board(self._board._size)  # pylint: disable=protected-access
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot view of the current game board."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current active player."""
        return self._current_player

    def status(self) -> Status:
        """Get the current game status."""
        return self._status

    def winner(self) -> Player | None:
        """Get the winner when the status equals 'X_WON' or 'O_WON'."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a shallow copy of the history of all moves in current game."""
        return self._history[:]  # Return shallow copy