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
        - Track move in history
        - Check for win or draw
        - Update current player if game continues

        Raises:
            GameOverError: When trying to move while game is over
            InvalidMoveError: When coordinates are invalid or cell occupied
        """
        # Check 1: Is game already over?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check 2: Are coordinates in-bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check 3: Is target cell empty?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue game; switch players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Restore game state to freshly initialized state."""
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Restore initial state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of current game state.

        Returns:
            Deep copy of board grid as list-of-list of Players or None.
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
            Status indicating game state (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won.

        Returns:
             Winner if game was won, else None
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve record of all played moves.

        Returns:
             List containing all Moves played in order.
        """
        return self._history.copy()  # Defensive copy