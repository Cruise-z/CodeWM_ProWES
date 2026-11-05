"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates moves, validates rules, and manages game state for Caro."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a board and starting player.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against game state and board constraints.
        Updates the game state accordingly.

        Raises:
            GameOverError: If the game has ended (X_WON, O_WON, or DRAW).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue playing, switch players
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Resets board to empty, history, winner, and status.
        Restores current player to first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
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
            The current Player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game status.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            Player who won, or None if game is ongoing or tie.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a snapshot of all moves played so far.

        Returns:
            A fresh list with copies of all Moves in order.
        """
        # Return a shallow copy to prevent external mutation
        return self._history.copy()