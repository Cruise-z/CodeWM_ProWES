"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates moves, validates input, handles game state transitions."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against current game state and board constraints.
        Updates internal game state accordingly.

        Raises:
            GameOverError: When the current game state is not IN_PROGRESS.
            InvalidMoveError: When the move is out-of-bounds or on an occupied cell.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to opponent
                self._current_player = (
                    Player.O if self._current_player == Player.X else Player.X
                )

    def reset(self) -> None:
        """Reset the game state to the initial conditions.

        Board is cleared, history is cleared, game state is set to IN_PROGRESS,
        and the current player is set to the original first player.
        """
        # Re-initialize board
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The Player object representing the current turn.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the game.

        Returns:
            The Status enum reflecting current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the last game, if applicable.

        Returns:
            Player who won or None if the game is incomplete or resulted in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a list of all moves played in this session.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()