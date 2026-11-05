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
        """Execute a move for the current player.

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
            # Winner determined, don't toggle player
            self._status = cast(Status, getattr(Status, f"{self._current_player.name}_WON"))
            self._winner = self._current_player
        elif self._board.is_full():
            # Board full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue playing, toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to default."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get an immutable copy of the current board.

        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            Player representing the current turn.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            Status representing the current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won the game, if applicable.

        Returns:
            Player who won the game or None if no win or draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get an immutable copy of all moves played so far.

        Returns:
            List containing all Moves made in order.
        """
        # Return a shallow copy to prevent mutation
        return self._history.copy()