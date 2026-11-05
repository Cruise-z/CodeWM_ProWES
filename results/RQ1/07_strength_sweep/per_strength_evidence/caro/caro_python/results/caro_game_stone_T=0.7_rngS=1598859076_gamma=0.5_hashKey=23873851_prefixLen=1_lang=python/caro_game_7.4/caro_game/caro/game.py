"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING
from .board import Board
from .errors import GameOverError, InvalidMoveError
from .types import Player, Status
from .move import Move
from .rules import has_five_or_more

if TYPE_CHECKING:
    from .types import Player, Status
    from .board import Board
    from .move import Move


class CaroGame:
    """Orchestrates moves, validates rules, handles game state transitions."""

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: Board dimension (must be >= 1). Defaults to 15.
            first_player: Who goes first. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempt a move at given position.

        Enforces validation precedence:
        1. If game is already over, raise GameOverError
        2. If coordinates are out-of-bounds, raise InvalidMoveError
        3. If the cell is already occupied, raise InvalidMoveError
        On success:
        - Update the board
        - Record the move in history
        - Check for win/draw state changes
        - Update current player if game still in progress

        Raises:
            GameOverError: When trying to move while game is not IN_PROGRESS
            InvalidMoveError: When coordinates are out-of-bounds or cell is occupied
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

        # All checks passed: apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner detected, update state
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue game: toggle to opponent
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Restore game state to freshly initialized state.

        Resets board to all None values, history, winner, and status.
        Current player is set to first_player.
        """
        # Re-initialize board
        self._board = Board(self._board.size)
        # Restore initial state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of current board state.

        Returns:
            Deep copy of board as 2d list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve current active player.

        Returns:
            Player who is to move next.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won.

        Returns:
            Winning player if game was won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve move history.

        Returns:
            List containing all played Moves.
        """
        return self._history.copy()  # Defensive copy