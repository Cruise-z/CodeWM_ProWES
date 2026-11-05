"""Orchestration module for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .types import Player, Status


class CaroGame:
    """Main engine for the Caro game.

    This class orchestrates the game state, validates moves,
    handles turn management, and detects wins or draws.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Defaults to 15.
            first_player: The player to start the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if self._check_win(row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def _check_win(self, row: int, col: int, player: Player) -> bool:
        """Check if the most recent move caused a win for the specified player.

        Args:
            row: The row index of the last move.
            col: The column index of the last move.
            player: The player who made the last move.

        Returns:
            True if the player wins, False otherwise.
        """
        from .rules import has_five_or_more
        return has_five_or_more(self._board, row, col, player)

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A two-dimensional list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player if the game ended in a win, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list of Move objects representing all moves played so far.
        """
        return self._history.copy()  # Return a copy to prevent external mutation