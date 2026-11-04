"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates moves, validates input, handles game state transitions."""

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X,
    ) -> None:
        """Initialize the CaroGame.

        Args:
            size: Size of the square board (default is 15).
            first_player: Player who starts the game (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player.

        Validates the move against game state and board constraints,
        updates the board and game state accordingly.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move violates rules (out-of-bounds or occupied).
        """
        # Check game state first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = cast(Status, getattr(Status, f"{self._current_player.name}_WON"))
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Switch to next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Board becomes empty, history is cleared, game state is IN_PROGRESS,
        and the starting player is restored to first_player.
        """
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A deep copy of the current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The current Player.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game status.

        Returns:
            The current Status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            Player who won (X_WON or O_WON) or None if no winner.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a snapshot of the move history.

        Returns:
            A shallow copy of the move history list.
        """
        # Return a copy to prevent external mutation
        return self._history.copy()