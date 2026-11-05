"""Engine implementation for the Caro game.

This module contains the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro (Gomoku) implementation.

    This class manages the complete game lifecycle including:
    - Game state tracking (board, players, status)
    - Move validation and application
    - Win/draw condition detection
    - Game reset functionality
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15)
            first_player: Player to start (default Player.X)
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
            row: Target row coordinate (0-based)
            col: Target column coordinate (0-based)

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is invalid (out of bounds,
                              occupied cell, or illegal placement)
        """
        # Validate preconditions in strict order
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected - set status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle _current_player since game is finished
        else:
            # Not won yet - check for draw or continue
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Game continues - switch player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset game to initial state.

        Restores the board to empty, clears history, sets status to
        IN_PROGRESS, removes winner, and restores initial first_player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve current board state.

        Returns:
            Deep copy of the board grid as list of lists
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get current active player.

        Returns:
            The player who is to make the next move
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            Current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if game ended in win.

        Returns:
            Winning player (Player.X or Player.O) if game ended in win,
            None if game is in progress or ended in draw
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve full move history.

        Returns:
            List of all Moves made in this game session
        """
        return self._history[:]