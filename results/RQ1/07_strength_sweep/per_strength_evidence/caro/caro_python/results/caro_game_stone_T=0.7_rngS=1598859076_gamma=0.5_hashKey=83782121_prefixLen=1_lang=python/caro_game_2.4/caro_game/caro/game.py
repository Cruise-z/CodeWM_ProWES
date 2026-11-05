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
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is Player.X).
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

        On success:
        - Set the cell to the current player
        - Append Move to history
        - Check for win condition
        - If win: set status and winner, don't toggle player
        - Else if board is full: set status to DRAW
        - Else: toggle current player

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # 1) Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't toggle player as game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue playing - toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board.size)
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
        """Get the current active player.

        Returns:
            The player who is about to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won.

        Returns:
            The winning player if the game has ended in a win, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()