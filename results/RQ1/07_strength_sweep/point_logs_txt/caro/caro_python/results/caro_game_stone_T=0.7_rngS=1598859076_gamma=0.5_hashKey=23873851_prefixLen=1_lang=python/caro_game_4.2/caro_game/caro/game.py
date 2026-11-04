"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state, moves, and win conditions.

    The game follows these rules:
    - Two players (X and O) take turns placing stones on a 15x15 grid
    - Player X starts first
    - A player wins by placing five or more stones in a row (horizontally,
      vertically, or diagonally)
    - The game ends in a draw if the board fills without a winner
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player who moves first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified position.

        Validates the move according to these rules in order:
        1. If game status is not IN_PROGRESS, raise GameOverError
        2. If coordinates are out-of-bounds, raise InvalidMoveError
        3. If the cell is already occupied, raise InvalidMoveError
        4. Otherwise, place the stone, record the move, and update game state

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied)
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player; game is over
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player and continue
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Clears the board, history, resets the current player to first player,
        and sets the game status back to IN_PROGRESS.
        """
        self._board = Board(15)  # Re-initialize with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if the game was won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()