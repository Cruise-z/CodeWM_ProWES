"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and moves.

    This class handles game validation, state transitions, and
    maintaining the game history.

    Attributes:
        _board: The underlying game board.
        _current_player: The player whose turn it currently is.
        _first_player: The player who started the game.
        _status: The current status of the game.
        _winner: The winning player, if any.
        _history: The sequence of moves made in the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.

        Args:
            size: The dimension of the square board. Must be at least 1.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place a stone at the given position.

        The method enforces validation precedence:
        1. First checks if the game is over, raising GameOverError if so.
        2. Then verifies position is within bounds.
        3. Finally verifies that the cell is empty.

        On success:
        - Places the stone at the given position.
        - Records the move in the history.
        - Checks for a win condition.
        - If win, sets the appropriate status and winner.
        - If no win and board is full, sets draw status.
        - Otherwise, toggles the current player.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Place the stone
        self._board.set_cell(row, col, self._current_player)

        # Record move
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Resets the game to its initial state.

        Resets the board to empty, clears history, resets the current player
        to the first player, and resets the game status to IN_PROGRESS.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the current board state.

        Returns:
            The current board's state as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player whose turn it currently is.

        Returns:
            The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winning player, if any.

        Returns:
            The winner of the game or None if it's a draw or in progress.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a shallow copy of the move history.

        Returns:
            The list of moves made in the game.
        """
        return self._history[:]