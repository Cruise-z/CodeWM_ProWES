"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for managing Caro game state and transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The number of rows and columns in the square board.
                  Must be a positive integer.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        Validation order is strictly enforced:
        1) If status != IN_PROGRESS: raise GameOverError
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError
        On success: update board, append to history, check win/draw conditions.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or occupied.
        """
        # 1) Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player when winner is determined
            return

        # Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(15)  # Reinitialize board
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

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
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if the game has ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()