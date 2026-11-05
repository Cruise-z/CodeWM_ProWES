"""
Engine implementation for the Caro game.

This module provides the CaroGame class which orchestrates the game state,
handles move validation, turn management, and win/draw detection.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the main game engine for Caro.

    This class orchestrates game state changes, move validation,
    turn handling, and win/draw detection according to Caro game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the given parameters.

        Args:
            size: The size of the square game board (default 15).
            first_player: The player who goes first (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        This method handles the full game state transition for a move,
        including validation, board update, win/draw detection, and
        current player toggling.

        The validation order is strictly enforced:
        1. Check if game is over (raise GameOverError if so)
        2. Check if position is within bounds (raise InvalidMoveError if not)
        3. Check if cell is empty (raise InvalidMoveError if not)

        After valid move:
        - Update board with the player's piece
        - Record the move in history
        - Check for win condition
        - If win, set appropriate status and winner
        - If draw, set draw status
        - Otherwise, toggle current player

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the position is out of bounds or occupied.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate position is within bounds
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
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Don't change player when someone wins
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This will:
        - Empty the board
        - Clear move history
        - Set game status to IN_PROGRESS
        - Set winner to None
        - Set current player to the first player
        """
        self._board = Board(15)  # recreate with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board grid showing current positions.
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
            The current game state (Status.IN_PROGRESS, Status.X_WON,
            Status.O_WON, or Status.DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has been won.

        Returns:
            The winning player (Player.X or Player.O) if the game was won,
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of all moves made in the game.

        Returns:
            A shallow copy of the list of all moves.
        """
        return self._history.copy()