"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Caro game engine orchestrating turns, validation precedence, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with a board of specified size and first player.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        The move is validated according to strict precedence:
        1. Check if game is over (GameOverError)
        2. Check if coordinates are within bounds (InvalidMoveError)
        3. Check if cell is empty (InvalidMoveError)
        If all validations pass:
        - Set the cell to current player
        - Record the move in history
        - Check for win condition
        - If win, set winner and status accordingly
        - Else if board is full, set status to DRAW
        - Else switch player

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Validation precedence
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Clears the board, history, and resets status to IN_PROGRESS.
        The current player is restored to the first player.
        """
        self._board = Board(15)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if game ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of all moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()