"""Orchestration engine for the Caro game implementation."""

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
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move coordinates are out of bounds or the cell is occupied.
        """
        # Check if the game is over before validating the move
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as the game has ended
            return

        # Check for draw (board is full)
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues - toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to the initial conditions."""
        # Reset the board to empty
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset status to IN_PROGRESS
        self._status = Status.IN_PROGRESS
        # Reset winner to None
        self._winner = None
        # Reset current player to first player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the board grid representing the current game state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """Get the winner of the game if it has ended.

        Returns:
            The winning player (Player.X or Player.O) if the game ended in a win,
            or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game so far.

        Returns:
            A list of Move objects representing the history of the game.
        """
        return self._history[:]