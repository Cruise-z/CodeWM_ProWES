"""Engine implementation for the Caro game."""

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Engine class managing the Caro game state and logic.

    This class orchestrates game operations including moves, validation,
    win detection, and state transitions.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board (default is 15).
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

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        # Step 1: Validate the game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is already over")

        # Step 2: Validate the position is in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Invalid move: Cell ({row}, {col}) is out of bounds for a {self._board.size}x{self._board.size} board")

        # Step 3: Validate the position is not occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Invalid move: Cell ({row}, {col}) is already occupied")

        # All validations pass - proceed with the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle _current_player as game is over
            return

        # Not won yet, check for a draw (full board)
        if self._board.is_full():
            self._status = Status.DRAW
            # Do NOT toggle _current_player as game is over
            return

        # Game continues, toggle current player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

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
        """Get the player who is making the next move."""
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended with a win, or None."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history."""
        return self._history[:]