"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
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
    """Engine for playing Caro (Five-in-a-Row) games.

    This class manages the complete game lifecycle including board state,
    move validation, turn management, win detection, and reset functionality.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width and height. Default is 15.
            first_player: Player to start the game. Default is X.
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
            row: Board row (0-based) to place the player.
            col: Board column (0-based) to place the player.

        Raises:
            GameOverError: If the current status is not Status.IN_PROGRESS.
            InvalidMoveError: If move coordinates are invalid or cell is not
                empty.
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass, proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # 4) Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update winner and status
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do not change player because winner is determined
        else:
            # 5) Check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do not change player because it's already in final state
            else:
                # 6) No wins or draw, proceed to next player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset game to initial state.

        This clears board, history, and restores initial settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board grid.

        Returns:
            A 2-D list representing current board with None for empty cells.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get current player.

        Returns:
            The active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Check current status of the game.

        Returns:
            Current game Status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Check if a winner exists.

        Returns:
            Winning Player if the status indicates a win, or None if game
                is still in progress or ended in Draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Access the complete move history.

        This returns a copy so changes won't affect internal state.

        Returns:
            List of all Moves in this game.
        """
        return self._history[:]