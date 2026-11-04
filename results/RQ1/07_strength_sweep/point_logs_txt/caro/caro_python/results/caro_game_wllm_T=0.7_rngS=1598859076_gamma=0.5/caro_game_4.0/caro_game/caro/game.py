"""Orchestration module for the Caro game implementation."""

from typing import List, Final
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The main game engine that orchestrates moves, validates actions, and manages game state."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Player = first_player
        self._first_player: Final[Player] = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.

        Args:
            row: The row index where the move will be made.
            col: The column index where the move will be made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move coordinates are out of bounds or the cell is occupied.
        """
        # Check if the game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if the coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        else:
            # Check if the board is full (draw)
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to the other player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid represented as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The Player who is currently active.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current Game Status.
        """
        return self._status

    def winner(self) -> Player | None:
        """Get the winner of the game if it has ended.

        Returns:
            The Player who won, or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A list of Move objects representing all moves made so far.
        """
        return self._history[:]