"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .types import Player, Status


class CaroGame:
    """Main engine for managing Caro game state and rules.

    This class orchestrates the game flow including:
    - Validating moves according to game rules
    - Tracking current player, game status, and winner
    - Managing move history
    - Handling game resets
    """

    __slots__ = (
        "_board",
        "_current_player",
        "_first_player",
        "_status",
        "_winner",
        "_history",
    )

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The number of rows/columns of the square board. Defaults to 15.
            first_player: The player to make the first move. Defaults to Player.X.
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the given position.

        Args:
            row: The row index of the position to play.
            col: The column index of the position to play.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the position is out-of-bounds or occupied.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if position is in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if position is occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if self._check_win(row, col):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game ended
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player since game continues
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def _check_win(self, row: int, col: int) -> bool:
        """Check if the last move at (row, col) resulted in a win for the current player.

        Args:
            row: The row index of the last move.
            col: The column index of the last move.

        Returns:
            True if the current player wins with this move, False otherwise.
        """
        from .rules import has_five_or_more  # Import here to avoid circular dependency
        return has_five_or_more(
            self._board, row, col, self._current_player
        )

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board._size)  # Reinitialize with same size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A two-dimensional list representing the current game board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently playing.

        Returns:
            The player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if any.

        Returns:
            The winning player, or None if the game hasn't been won yet or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list containing all moves that have been played so far, in order.
        """
        return self._history[:]  # Return shallow copy