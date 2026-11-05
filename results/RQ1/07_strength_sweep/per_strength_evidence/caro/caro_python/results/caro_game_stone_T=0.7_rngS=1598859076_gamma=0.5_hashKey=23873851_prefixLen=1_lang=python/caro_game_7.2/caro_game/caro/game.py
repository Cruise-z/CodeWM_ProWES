"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast
from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates moves, validates input, handles game state transitions."""

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: Dimensions of the square board (default 15).
            first_player: Player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at given row and col.

        Validates the move against current game state and board constraints.
        Updates the game state accordingly, including winner detection and
        turn management.

        Raises:
            GameOverError: When trying to move while game is over.
            InvalidMoveError: When the move is out-of-bounds or on occupied cell.
        """
        # Validation precedence: 1) Is game already over?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Are coordinates in-bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Is target cell empty?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = cast(Status, getattr(Status, f"{self._current_player.name}_WON"))
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Switch to next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to a new game with same initial conditions.

        Resets board to all None values, history, winners, and status.
        Restores starting player.
        """
        # Re-initialize board
        self._board = Board(self._board.size)
        # Re-initialize game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Re-initialize move history
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of current board as a list-of-lists.

        Returns:
            Deep copy of board grid showing all current placements.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve current active player.

        Returns:
            Player who is next to move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Status representing the current condition of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won.

        Returns:
            Player who won the game if status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve full move history.

        Returns:
            A new list with copies of all Moves played so far.
        """
        return self._history.copy()