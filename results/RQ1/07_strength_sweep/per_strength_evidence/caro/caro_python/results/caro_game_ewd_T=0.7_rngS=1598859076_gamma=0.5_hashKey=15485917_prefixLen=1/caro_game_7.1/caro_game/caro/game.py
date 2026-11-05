"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which orchestrates game
state management, move validation, player turns, and win/draw detection.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Core game engine for managing Caro game state and logic."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        The method follows strict validation precedence:
        1) First checks if the game is already over, and raises GameOverError if so
        2) Then verifies coordinates are within bounds
        3) Then verifies that the cell is not occupied
        On successful validation:
        - Places the current player's stone
        - Records the move
        - Checks if this move resulted in a win or a draw
        - Updates player turn accordingly

        Args:
            row: The row index where the stone is to be placed (0-indexed).
            col: The column index where the stone is to be placed (0-indexed).

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS
            InvalidMoveError: If the coordinates are outside the board or the cell
                              is already occupied
        """
        # Check if game is already over before performing other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition after the placement
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn if still IN_PROGRESS
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the board to empty state with all cells set to None,
        clears history, resets the current player to the first player
        (from initialization), and resets the game status to IN_PROGRESS
        while ensuring the _winner is None.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state.

        Returns:
            A deep copy of the internal board representation as
            a 2D list of Players or Nones, allowing safe external inspection.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The Player object (Player.X or Player.O) that is currently active
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status enumeration (IN_PROGRESS, X_WON, O_WON, DRAW) showing game outcome
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player (if game ended with a win).

        Returns:
            The Player object (Player.X or Player.O) that won if a win was achieved;
            None if the current game status is not X_WON or O_WON or if it was drawn
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made during gameplay.

        Returns:
            An independent view of the history; modifications of returned list will not affect the internal state
        """
        return self._history[:]