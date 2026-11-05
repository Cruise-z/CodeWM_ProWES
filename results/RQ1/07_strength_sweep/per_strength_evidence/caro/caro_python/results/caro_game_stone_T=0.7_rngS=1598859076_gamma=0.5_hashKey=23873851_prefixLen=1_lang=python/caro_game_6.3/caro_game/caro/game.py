"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Orchestrates moves, validates rules, and manages game state for Caro."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a board and starting player.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against game state and board constraints.
        Updates the game state accordingly.

        Raises:
            GameOverError: If the game has ended (X_WON, O_WON, or DRAW).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Step 1: Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game state to the initial conditions.

        The board becomes empty, history is cleared, game state is set to
        IN_PROGRESS, winner is cleared, and current player is set to first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A deep copy of the current grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The Player who is currently making moves.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game state.

        Returns:
            Status indicating current game state (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            Player who won the game, or None if the game is incomplete or
            ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a list of all moves played in this session.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()