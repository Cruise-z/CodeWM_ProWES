"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Caro game engine orchestrating turns, validation precedence, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with a board of specified size and first player.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        The move is validated according to strict precedence:
        1. First, check if the game is over (raise GameOverError if so)
        2. Then check if coordinates are within bounds (raise InvalidMoveError if not)
        3. Then check if the cell is empty (raise InvalidMoveError if not)
        
        If all validations pass, the board is updated and the state transitioned.
        Win or draw conditions are checked, and player toggling occurs if needed.

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # 1. Check if game is over (before any other validation)
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed: make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player (game over)
            return

        # Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue playing: toggle current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winner (X or O) if the game has ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()