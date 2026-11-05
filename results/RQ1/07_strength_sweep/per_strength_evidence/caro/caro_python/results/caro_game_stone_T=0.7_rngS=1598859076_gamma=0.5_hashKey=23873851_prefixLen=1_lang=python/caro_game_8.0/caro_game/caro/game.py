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
            size: Board dimension; must be >= 1.
            first_player: Player who moves first.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Register a move at given position.

        Validates in this strict order:
        1. If game is already over, raise GameOverError
        2. If coordinates are out-of-bounds, raise InvalidMoveError
        3. If cell is already occupied, raise InvalidMoveError
        4. If validation passes, place the stone, record move, then check
           for win/draw status

        Raises:
            GameOverError: When trying to move while game is not IN_PROGRESS
            InvalidMoveError: When coordinates are invalid or cell occuppied
        """
        # Step 1: Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is free
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        # Place player stone
        self._board.set_cell(row, col, self._current_player)

        # Record this move
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has Five_or_more(self._board, row, col, self._current_player):
            # Winner determined; do not switch players
            self._status = (
                Status.X_WON if self._current_player == Player.X
                else Status.O_WON
            )
            self._winner = self._current_player
        else:
            # Not a win; consider draw or continue
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Continue playing; toggle to opponent
                self._current_player = (
                    Player.O if self._current_player == Player.X
                    else Player.X
                )

    def reset(self) -> None:
        """Restore game state to freshly initialized state."""
        # Re-initialize board
        self._board = Board(self._board.size)
        
        # Restore initial state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List[Optional[Player]]]:
        """Provide a snapshot of current game state.

        Returns:
            Deep copy of board grid with player identifiers or None
        """
        # Using _board.to_matrix() which provides a safe copy
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve player whose turn it is.

        Returns:
            Player currently making next move
        """
        return self._current_player

    def status(self) -> Status:
        """Obtain global game state indicator.

        Returns:
            Status.IN_PROGRESS, X_WON, O_WON, or DRAW
        """
        return self._status
        
    def winner(self) -> Optional[Player]:
        """Retrieve winner if game concluded with victory.

        Returns:
            Winning player or None if game is not over or is a draw
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Provide read-only access to move chronology.

        Returns:
            Copy or view of list of all valid moves played so far
        """
        # Defensive copy to prevent external mutation
        return self._history[:]