"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and handles game progression including wins and draws.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates the game mechanics including move validation,
    state management, and win/draw condition checking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at the given position.

        The method enforces validation precedence:
        1. First checks if the game is already over (GameOverError),
        2. Then verifies board boundaries (InvalidMoveError),
        3. Then verifies cell emptiness (InvalidMoveError),
        4. Finally places the stone and checks for win/draw conditions.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the specified position is out-of-bounds or
                              occupiers by another player.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Place stone
        self._board.set_cell(row, col, self._current_player)
        
        # Record move
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game to initial state.

        Clear board, resets history, sets game status back to IN_PROGRESS,
        and resets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns current board state as a matrix.

        Provides read access to the current board layout.

        Returns:
            Deep copy of the current board represented as list of list of players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns current player.

        The current player is either Player.X or Player.O.

        Returns:
            The active player for the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns current game status.

        The status can be IN_PROGRESS, X_WON, O_WON, or DRAW.

        Returns:
            The current phase of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns winning player if a win condition was met.

        When game status is X_WON or O_WON, returns the winning player.
        Otherwise, returns None.

        Returns:
            The victorious player or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns move history.

        Provides read access to all successful moves made in the current game.

        Returns:
            Copy of the history list of moves.
        """
        return self._history[:]