"""Orchestration logic for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """The central game engine that orchestrates moves, state transitions, and validation."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied cell).
        """
        # 1. Validate status first - GameOverError before any other checks
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate move coordinates against board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate that the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed - proceed with the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set winner and status
            self._winner = self._current_player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            # Do not toggle player as win ends the game
            return

        # No win yet - check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues - toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid layout.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently active.

        Returns:
            The current playing player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has been won.

        Returns:
            The winning player, or None if the game is not yet won or is a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()