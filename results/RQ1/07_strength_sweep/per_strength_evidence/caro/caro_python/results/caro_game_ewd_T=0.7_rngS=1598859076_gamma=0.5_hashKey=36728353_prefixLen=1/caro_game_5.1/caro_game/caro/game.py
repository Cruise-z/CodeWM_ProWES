"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro game logic.

    Orchestrates game state, validation, turn management, and win/draw detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board (default is 15).
            first_player: The player who makes the first move (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1. If game is not in progress → raise GameOverError
        2. If move is out of bounds → raise InvalidMoveError
        3. If cell is not empty → raise InvalidMoveError

        On successful placement:
        - Updates board with new stone
        - Appends move to history
        - Checks for winning condition
        - Updates status and winner if won, or toggles player if in progress

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended (won/drawn).
            InvalidMoveError: If the move is invalid:
                             - Out of bounds
                             - Cell already occupied
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when game is not in progress")

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Invalid move at ({row}, {col}): out of bounds for a {self._board.size}x{self._board.size} board")

        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Invalid move at ({row}, {col}): cell already occupied")

        # All validations pass - proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do NOT toggle player
        else:
            # Not won yet - check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do NOT toggle player
            else:
                # Game continues
                self._toggle_current_player()
                self._status = Status.IN_PROGRESS

    def _toggle_current_player(self) -> None:
        """Toggle the current player between X and O."""
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a deep copy of the current board matrix.

        This ensures external access to board state without risk of mutation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is making the next move."""
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game was won, or None if ongoing or drawn."""
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a copy of the move history."""
        return self._history[:]