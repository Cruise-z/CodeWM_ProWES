"""Game engine for the Caro game responsible for orchestration and state management."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state, moves, and win checks."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board grid; must be >= 1.
            first_player: The player who will start the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a move by the current player.

        Follows strict validation precedence:
        1. If game is not in progress, raise GameOverError
        2. If position is out of bounds, raise InvalidMoveError
        3. If cell is occupied, raise InvalidMoveError
        4. Otherwise, make the move, update history, and check for win/draw

        Args:
            row: Zero-based row index.
            col: Zero-based column index.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Check: Is the game over?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check: Is the move in bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check: Is the cell empty?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Process the successful move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player, end game
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # No win or draw: change player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn itcurrently is."""
        return self._current_player

    def status(self) -> Status:
        """Get the current game status."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won, otherwise None."""
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game."""
        return self._history[:]