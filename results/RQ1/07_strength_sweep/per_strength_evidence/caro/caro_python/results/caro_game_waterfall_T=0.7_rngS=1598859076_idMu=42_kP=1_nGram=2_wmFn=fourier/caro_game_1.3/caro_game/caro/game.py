"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Orchestrates the Caro game state, moves, and win detection."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player to start the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Check if game is over before any other validations
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player after win
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if any.

        Returns:
            The winning player, or None if the game is still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A list of Move objects representing the game history.
        """
        return self._history.copy()