"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and moves.

    This class handles game validation, state transitions, and win/draw detection.
    It maintains the game board, current player, game status, and move history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified location.

        The method follows strict validation precedence:
        1. Check if the game is over (status != IN_PROGRESS)
        2. Check if coordinates are within bounds
        3. Check if cell is empty
        On success, update the board and check for win/draw conditions.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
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
        """Reset the game to its initial state.

        Clears the board, resets history, and returns the game to IN_PROGRESS status.
        The first player is restored to the initial starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board represented as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player who is currently allowed to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The player who won the game, or None if the game is not yet won.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A shallow copy of the move history.
        """
        return self._history[:]