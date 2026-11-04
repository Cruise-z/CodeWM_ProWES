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

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate that cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle the player since the game has ended
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # No win or draw, toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A two-dimensional list representing the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Player | None:
        """Get the winning player, if any.

        Returns:
            The player who won, or None if the game is still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()