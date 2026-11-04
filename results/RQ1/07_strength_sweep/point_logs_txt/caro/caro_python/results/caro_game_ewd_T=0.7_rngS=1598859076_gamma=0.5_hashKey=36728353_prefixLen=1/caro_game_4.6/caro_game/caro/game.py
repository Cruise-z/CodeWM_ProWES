"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro logic.

    Orchestrates game state updates, validation, turn management, and win/draw
    detection. Maintains board, history, and current player information.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who goes first (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Enforces validation precedence:
        1. Check if the game is already over (raise GameOverError)
        2. Check if the position is in bounds
        3. Check if the position is empty
        On successful validation, places the stone and checks for win/draw.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game is already over (WIN/DRAW).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # 1. Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended")

        # 2. Check if the position is in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Move ({row}, {col}) is out of bounds")

        # 3. Check if the position is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cell ({row}, {col}) is already occupied")

        # All validations pass - proceed with the move
        self._board.set_cell(row, col, self._current_player)

        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the winner and status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle _current_player since game is over
        else:
            # Not a winning move; check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do NOT toggle _current_player since game is over
            else:
                # Game continues, toggle the player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player who is to make a move."""
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win, otherwise None."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history."""
        return self._history.copy()