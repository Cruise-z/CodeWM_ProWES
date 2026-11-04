"""Orchestration module for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main game engine for Caro.

    This class orchestrates the game state, validates moves,
    handles turn management, and detects wins/draws.

    Attributes:
        _board: The game board instance.
        _current_player: The player whose turn it is.
        _first_player: The player who starts the game.
        _status: Current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        _winner: The winning player, if any; None otherwise.
        _history: List of all moves made in the current game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player to start. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if the move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move on the board
        self._board.set_cell(row, col, self._current_player)

        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set winner and status
            self._winner = self._current_player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            # Do not change current_player as the game has ended
            return

        # Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the internal board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current active player.

        Returns:
            The player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game ended with a win.

        Returns:
            The winning player, or None if the game didn't end in a win.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the history list.
        """
        return self._history.copy()