"""Engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro logic.

    This class manages the game state, validates moves according to Caro rules,
    determines game outcome (win/draw), and maintains move history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size: The width and height of the square board (default is 15).
            first_player: Which player starts (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended (won/draw).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is already over")

        # Step 2: Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Move ({row}, {col}) is out of bounds for a {self._board.size}x{self._board.size} board")

        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cannot place a stone at ({row}, {col}) because it's already occupied")

        # Step 4: Make the move on the board
        self._board.set_cell(row, col, self._current_player)

        # Step 5: Add to history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 6: Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game state: mark winner and end game
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle current player: we've already set the winner
        else:
            # Step 7a: Check if the board is full, indicating a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do NOT toggle current player: we've already set the status to draw
            else:
                # Step 7b: Toggle the current player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move."""
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win, or None if in progress or draw."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history."""
        return self._history.copy()