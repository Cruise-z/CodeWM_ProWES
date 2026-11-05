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
        """Initialize the Caro game with the given board size and first player.

        Args:
            size (int): The size of the square board. Defaults to 15.
            first_player (Player): The player who goes first. Defaults to Player.X.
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
        1. If status != IN_PROGRESS: raise GameOverError before any other check
        2. If not board.in_bounds(row, col): raise InvalidMoveError
        3. If not board.is_empty(row, col): raise InvalidMoveError
        On success, update the board and history, then check for win/draw conditions.

        Args:
            row (int): The row coordinate of the move.
            col (int): The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or occupies a cell.
        """
        # Validate game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as game is over
            return

        # Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player if game is still in progress
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(15)  # Reinitialize board to default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board.

        Returns:
            list[list[Player | None]]: A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current active player.

        Returns:
            Player: The player who is to make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            Status: The current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won.

        Returns:
            Player | None: The winning player if game is won; otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            list[Move]: A shallow copy of the move history.
        """
        return self._history.copy()