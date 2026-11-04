"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state transitions and rule validation."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the CaroGame.

        Args:
            size: The size of the square board (default is 15).
            first_player: Player who starts the game (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move according to the game rules and updates the game state.
        The order of validation is strict:
        1. Check if the game is already over (GameOverError)
        2. Check if the position is within bounds (InvalidMoveError)
        3. Check if the cell is empty (InvalidMoveError)

        If validation passes:
        - Places the current player's mark on the board.
        - Records the move in history.
        - Checks for win conditions.
        - Handles win/draw transitions and player switching appropriately.

        Args:
            row: Target row position.
            col: Target column position.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move violates any rule (out-of-bounds or occupied).
        """
        # 1. Check game state
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Handle win
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Handle draw
            self._status = Status.DRAW
        else:
            # Continue game; switch players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        This clears the board, resets the move history, resets the player
        and status to their initial values.
        """
        # Re-initialize board to default empty state
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A new 2D list reflecting current board positions.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is.

        Returns:
            The current Player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            Current Status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            Player who won if game is X_WON or O_WON;
            None if game is IN_PROGRESS or DRAW.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a list of all moves played so far.

        Returns:
            A shallow copy of the move history.
        """
        # Return a shallow copy to prevent external mutation
        return self._history.copy()