"""Engine implementation for the Caro game.

This module contains the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game engine for Caro.

    This class manages the complete game lifecycle, handling player turns,
    move validation, win condition detection, and state tracking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15).
            first_player: Player to start the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player.

        Args:
            row: Target row coordinate.
            col: Target column coordinate.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check if coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed - proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle current player
        else:
            # Not a winning move, check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do NOT toggle current player
            else:
                # Game continues - switch player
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
            A 2D list representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player if the game ended in a win, or None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list of all Moves made in the current game.
        """
        return self._history[:]