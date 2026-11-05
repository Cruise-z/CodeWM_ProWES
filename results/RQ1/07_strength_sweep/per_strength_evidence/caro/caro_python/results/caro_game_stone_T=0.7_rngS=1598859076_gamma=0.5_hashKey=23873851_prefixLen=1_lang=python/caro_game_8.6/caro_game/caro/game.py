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
        self, size: int = 15, first_player: Player = Player.X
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
        """Attempt a move at given position.

        Validates the move against current game state and board constraints.
        Updates internal game state upon success.

        Raises:
            GameOverError: When trying to play when already ended.
            InvalidMoveError: When the move is out-of-bounds or on occupied cell.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, cast(str, self._current_player.value))
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Switch to opponent
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Restore game state to freshly initialized configuration.

        Board becomes empty, history is cleared, game state resets to
        IN_PROGRESS, winner is cleared, and current player switches back
        to first_player.
        """
        # Re-initialize board with same size
        old_size = self._board.size
        self._board = Board(old_size)
        # Clears history and winner, resets state
        self._history = []
        self._winner = None
        # Restore original starting player
        self._current_player = self._first_player
        # Status always starts fresh
        self._status = Status.IN_PROGRESS

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a snapshot of board's current state.

        Returns:
            Deep copy of board grid, with Players or None representing each
                cell (for external observation purposes).
        """
        # Map string values back to Player enumeration
        matrix = self._board.to_matrix()
        converted = []
        for row in matrix:
            new_row = []
            for val in row:
                if val is None:
                    new_row.append(None)
                else:
                    # Since board stores str values, need matching enum
                    # This relies upon Player.value being equal to string repr
                    # which is guaranteed for this design
                    player_val = cast(Player, Player(val))
                    new_row.append(player_val)
            converted.append(new_row)
        return converted

    def current_player(self) -> Player:
        """Retrieve current playing player.

        Returns:
            Player who is next to move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was concluded with victory.

        Returns:
             Winner if game was won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve move records from current game instance.

        Returns:
             List containing all past moves (shallow-copy of history).
             Test code must not mutate returned list.
        """
        return self._history.copy()