"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, detects wins/draws, and maintains
    the game history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The size of the square board (default: 15).
            first_player: The player who starts the game (default: Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified location.

        Validates the move against game state and board constraints, then
        updates the game state accordingly.

        Args:
            row: Target row to place the stone.
            col: Target column to place the stone.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move violates any game rule.
        """
        # Check game state first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check cell occupancy
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; make the move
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
            # Switch to next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Clears the board, resets history, sets the status to IN_PROGRESS,
        and resets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            Player.X or Player.O representing the active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won the game, if applicable.

        Returns:
            Player.X or Player.O if the game was won by a player;
            None if the game hasn't been won yet (IN_PROGRESS or DRAW).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()