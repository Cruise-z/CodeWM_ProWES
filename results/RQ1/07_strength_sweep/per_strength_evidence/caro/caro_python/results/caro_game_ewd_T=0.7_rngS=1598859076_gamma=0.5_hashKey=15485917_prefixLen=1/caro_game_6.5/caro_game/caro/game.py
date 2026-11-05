"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine that orchestrates game state and moves."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (must be >= 1).
            first_player: The player who starts the game (Player.X or Player.O).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified location.

        The method follows strict validation precedence:
        1. Check if the game is over, raise GameOverError if needed.
        2. Check if coordinates are valid, raise InvalidMoveError if not.
        3. Check if cell is occupied, raise InvalidMoveError if it is.
        4. Update board and record the move, then determine winner/draw.
        5. Toggle player or set winner/draw state.

        Args:
            row: The row index of the cell to place the stone (0-indexed).
            col: The column index of the cell to place the stone (0-indexed).

        Raises:
            GameOverError: If the current game status is not Status.IN_PROGRESS
            InvalidMoveError: If the coordinates are invalid, or the cell
                              is already occupied.
        """
        # 1. Check if game is over before performing validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinates are valid for the current board
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed; update the board
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # 5. Check for win condition using new board state
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # No win or draw, toggle player for next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board representation as a matrix."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player."""
        return self._current_player

    def status(self) -> Status:
        """Get the current game status."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, None if still in progress or drawn."""
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves."""
        return self._history[:]