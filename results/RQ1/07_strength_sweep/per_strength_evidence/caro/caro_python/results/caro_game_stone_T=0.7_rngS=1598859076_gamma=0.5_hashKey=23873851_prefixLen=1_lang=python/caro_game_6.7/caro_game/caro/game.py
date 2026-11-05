"""Orchestration engine for the Caro game."""

from typing import List, Optional, Union

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates moves, validates input, handles game state transitions."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against current game state and applies it if valid.

        Enforces validation precedence:
        1. If game is not IN_PROGRESS, raises GameOverError
        2. If coordinates are out-of-bounds, raises InvalidMoveError
        3. If the cell is already occupied, raises InvalidMoveError

        On success:
        - Places the current player's mark on the cell
        - Records the move in history
        - Detects win conditions
        - Handles win/draw state transitions
        - Alternates player if game continues

        Raises:
            GameOverError: When trying to move while game is not IN_PROGRESS.
            InvalidMoveError: When coordinates are out-of-bounds or cell is occupied.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
            # Do NOT toggle player - winner keeps playing
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue game - alternate players
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Resets:
        - Board to all None values
        - History to empty list
        - Winner to None
        - Current player back to first player
        - Game status to IN_PROGRESS
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Return a snapshot of the current board state.

        Returns:
            A deep copy of the current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The current Player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game state.

        Returns:
            Game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game was won.

        Returns:
            Winning player (X or O) if game was won, None if draw or in progress.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a snapshot of all played moves.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()