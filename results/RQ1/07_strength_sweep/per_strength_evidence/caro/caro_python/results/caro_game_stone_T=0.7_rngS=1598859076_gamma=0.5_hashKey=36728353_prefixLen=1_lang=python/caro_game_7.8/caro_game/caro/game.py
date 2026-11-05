"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine for the Caro game logic.

    This class manages the complete game lifecycle including:
    - Game state tracking (board, players, status)
    - Move validation and application
    - Win/draw condition detection
    - Game reset functionality
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15x15)
            first_player: Player to start the game (default Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Args:
            row: Row coordinate for the move
            col: Column coordinate for the move

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied)
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check if the move is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if the cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed - proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the winner and status
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do not change player because winner is determined
        else:
            # Not a winning move - check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do not change player because it's already a DRAW
            else:
                # Game continues - switch to other player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state.

        Returns:
            Deep copy matrix representation of the board
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is making the next move.

        Returns:
            Current active player
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            Current game Status
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in win.

        Returns:
            Winning Player if the status is X_WON or O_WON, else None
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the complete move history.

        Returns:
            Shallow copy (or read-only) history list
        """
        return self._history.copy()