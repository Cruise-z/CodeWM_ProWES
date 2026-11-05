"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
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
            size: Board dimension; must be >= 1.
            first_player: Player who moves first.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at given row and col.

        Validates the move against current game state and applies it if valid.
        Updates the game state accordingly, including winner detection and
        status changes.

        Raises:
            GameOverError: When trying to move while game is not IN_PROGRESS.
            InvalidMoveError: When coordinates are out-of-bounds or cell is occupied.
        """
        # Step 1: Validate game is in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status =(Status.X_WON if self._current_player == Player.X
                           else Status.O_WON)
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Continue game; switch players
                self._current_player = (Player.O if self._current_player == Player.X
                                        else Player.X)

    def reset(self) -> None:
        """Restore game state to initial conditions.

        Resets the board to all None, clears history, resets current and winner,
        and reverts to first_player's turn.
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
        """Provide a snapshot of current game state.

        Returns:
            Deep copy of board grid as list-of-list of players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve currently active player.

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
             Winner if status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve all moves played so far.

        Returns:
             List containing all executed Moves.
        """
        return self._history.copy()  # Defensive copy