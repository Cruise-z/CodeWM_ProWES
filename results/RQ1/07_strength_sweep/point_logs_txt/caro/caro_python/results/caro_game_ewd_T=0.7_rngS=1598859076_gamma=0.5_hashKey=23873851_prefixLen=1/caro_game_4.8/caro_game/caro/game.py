"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main game engine coordinating moves, validation, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes the CaroGame with a board and first player.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place a stone at the specified location.

        Validates the move against game rules and updates game state accordingly.
        Raises exceptions if the move is invalid or the game has ended.
        The game state is only updated if the move succeeds.

        Args:
            row: The row index where the move should be placed.
            col: The column index where the move should be placed.
        """
        # Validation precedence: First check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if move is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game state to initial conditions.

        Board becomes empty, history is cleared, game status resets to IN_PROGRESS,
        and the current player is restored to the original first player.
        """
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a snapshot of the current board state.

        Returns:
            A deep copy of the current board's grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieves the player whose turn it currently is.

        Returns:
            The current active player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieves the current game status.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieves the winner of the game if applicable.

        Returns:
            The winning player (X or O) if the game was won, or None if the
            game was a draw or is still in progress.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieves the move history.

        Returns:
            A shallow copy of the move history list.
        """
        # Return a shallow copy to prevent external mutation
        return self._history.copy()