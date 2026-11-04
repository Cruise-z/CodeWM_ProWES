"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state
and implements the core game mechanics including move validation, turn
handling, win/draw detection, and history management.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, enforces validation
    rules, and determines win/draw conditions according to Caro game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game.

        Args:
            size: The size of the square board (default 15).
                  Must be a positive integer.
            first_player: The player who goes first (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        This method implements the core game logic including:
        1. Validates the game is still in progress
        2. Checks if the coordinates are within bounds
        3. Verifies the cell is empty
        4. Makes the move if valid
        5. Checks for wins or draws after the move
        6. Advances to the next player if the game continues

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended (won or draw).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Validation precedence: Game Over check first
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

        # Check for wins
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Don't change player as game has ended
            return

        # Check for draws
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Advance to next player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board, resets the game state, and prepares
        for a new game with the same first player.
        """
        # Reinitialize the board
        self._board = Board(self._board.size)
        
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board grid showing all placed stones.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state (Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player (Player.X or Player.O) if the game was won,
            or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of all moves made in the game.

        Returns:
            A shallow copy of the list of all moves played,
            ordered chronologically from earliest to latest.
        """
        return self._history.copy()