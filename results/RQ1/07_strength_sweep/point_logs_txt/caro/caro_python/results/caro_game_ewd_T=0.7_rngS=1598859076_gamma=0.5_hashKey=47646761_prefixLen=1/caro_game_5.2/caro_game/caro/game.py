"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the game flow,
managing board updates, player turns, win detection, and game state transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Represents a Caro game instance with full game orchestration logic.

    This class handles game initialization, player turns, move validation,
    win detection, game status management, and reset capabilities.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.

        Args:
            size: The size of the square game board. Defaults to 15.
            first_player: The player to make the first move. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified coordinates.

        Args:
            row: The zero-based row index for the move.
            col: The zero-based column index for the move.

        Raises:
            GameOverError: If the game has already ended (won/drawn).
            InvalidMoveError: If the move is invalid due to bounds or occupancy.
        """
        # Step 1: Check if game has already ended
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move by updating board and adding to history
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and game status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle the player since the game has ended
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 7: Toggle player and continue
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, resets the status to
        IN_PROGRESS, clears any winner, and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List["Player | None"]]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player (X or O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current game status.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game.

        Returns:
            The winning Player if the game has been won; otherwise, None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of all moves made in the current game.

        Returns:
            A shallow copy of the history list containing all Moves played.
        """
        return self._history[:]  # Return a shallow copy to prevent external modification