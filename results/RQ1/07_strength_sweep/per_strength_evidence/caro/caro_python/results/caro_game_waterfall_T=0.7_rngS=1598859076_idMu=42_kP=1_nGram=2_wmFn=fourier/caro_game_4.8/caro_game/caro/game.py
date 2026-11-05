"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main game engine for Caro.

    This class orchestrates the game state, validates moves,
    handles turn management, and detects wins/draws.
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
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Args:
            row: The row index of the position to play.
            col: The column index of the position to play.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the position is out of bounds or occupied.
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
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game has ended
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A new list of lists representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The player who is about to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended with a win.

        Returns:
            The winning player, or None if the game is in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves that have been played.
        """
        return self._history.copy()