"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for orchestrating Caro game play.

    This class handles game state management, move validation, win/draw detection,
    and turn management. It enforces the canonical rules and sequencing of the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (default is 15).
            first_player: The player to start the game (default is Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Enforces the following precedence order for validation:
        1. Game status check - raises GameOverError if not IN_PROGRESS
        2. Bounds check - raises InvalidMoveError if out of bounds
        3. Occupancy check - raises InvalidMoveError if cell occupied

        On success, updates the board and game state.

        Args:
            row: The row index to place the stone.
            col: The column index to place the stone.

        Raises:
            GameOverError: If the game has already ended (won/draw).
            InvalidMoveError: If the move is invalid (bounds or occupied cell).
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate occupancy
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since the game has ended
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT toggle player since the game has ended
            return

        # If no win or draw, proceed to next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and status,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a matrix.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player object representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status enumeration indicating current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has been won.

        Returns:
            The Player who won, or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a shallow copy of the move history.

        Returns:
            A list containing all Move objects made during the game.
        """
        return self._history.copy()