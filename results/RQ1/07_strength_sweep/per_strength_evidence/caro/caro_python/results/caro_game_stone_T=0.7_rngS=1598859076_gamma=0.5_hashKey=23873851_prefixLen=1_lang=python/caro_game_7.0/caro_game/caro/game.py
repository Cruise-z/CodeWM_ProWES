"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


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
        """Register a move at the specified location.

        Validates the move against current game state and applies it if valid.

        Raises:
            GameOverError: When the current game state is not IN_PROGRESS.
            InvalidMoveError: When the move is out-of-bounds or on an occupied cell.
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

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (Status.X_WON if self._current_player == Player.X
                           else Status.O_WON)
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to opponent
                self._current_player = (Player.O if self._current_player == Player.X
                                        else Player.X)

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Board is cleared, history is removed, game state is set to IN_PROGRESS,
        and the current player is restored to the starting player.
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
            A new 2d list mirroring the current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve which player has the current turn.

        Returns:
            Player who is to move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game is finished.

        Returns:
            Winning player if game ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve history of all played moves.

        Returns:
            List containing all Moves played so far.
        """
        # Return a shallow copy to prevent external mutation
        return self._history[:]