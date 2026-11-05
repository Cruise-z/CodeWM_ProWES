"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional, cast

from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine for the Caro game logic.

    This class manages the complete game lifecycle, handling player turns,
    move validation, win condition detection, and state progression.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15).
            first_player: Player to start the game (default Player.X).
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player at the specified coordinates.

        Args:
            row: Target row coordinate.
            col: Target column coordinate.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update winner and status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player (game ends here)
            return

        # Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues, toggle current player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and restores initial game settings.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board matrix.

        Returns:
            A new list of lists representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            One of Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            Winning Player if the status indicates a win, or None if the
            game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves (as Move tuples).
        """
        return self._history[:]