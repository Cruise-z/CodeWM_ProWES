"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state
transitions, move validation, turn handling, and win/draw detection.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, validates actions,
    and determines win/draw conditions according to Caro game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
                  Must be a positive integer.
            first_player: The player who starts the game (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        This method implements the core game logic:
        1. Validates the game is still in progress
        2. Checks if the coordinates are within bounds
        3. Verifies the cell is empty
        4. Makes the move if valid
        5. Checks for wins or draws
        6. Advances to the next player if game continues

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended (won or draw).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Check if game is over before any other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue game - toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board, resets game state, and prepares
        for a new game with the same starting conditions.
        """
        # Recreate the board to reset all cells
        self._board = Board(self._board.size)
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a 2D list of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player if game ended in a win, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of all moves made in the current game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()