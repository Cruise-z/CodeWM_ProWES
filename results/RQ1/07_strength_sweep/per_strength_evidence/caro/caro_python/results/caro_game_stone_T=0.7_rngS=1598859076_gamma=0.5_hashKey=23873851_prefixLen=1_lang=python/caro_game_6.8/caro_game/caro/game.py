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
            first_player: Player who moves first (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Register a move by the current player.

        Validates the move against game state and board constraints,
        updates the board, and checks for win/draw conditions.

        Raises:
            GameOverError: When trying to move while game is over.
            InvalidMoveError: When the move is out-of-bounds or on occupied cell.

        Note:
            After the move, if a win is achieved, players are not toggled.
            If the move fills the board without a win, game goes to DRAW.
        """
        # 1. Validate game is in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = cast(Status, getattr(Status, f"{self._current_player.name}_WON"))
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Continue playing
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Restore game state to freshly initialized state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve current state of board as a 2d list."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve current active player."""
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won, otherwise None."""
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve move history."""
        return self._history.copy()