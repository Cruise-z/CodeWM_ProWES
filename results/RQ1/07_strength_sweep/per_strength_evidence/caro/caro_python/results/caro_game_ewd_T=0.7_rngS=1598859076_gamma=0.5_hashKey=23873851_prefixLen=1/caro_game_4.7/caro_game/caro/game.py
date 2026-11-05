"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, detects wins/draws, and
    handles game state transitions.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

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
        """Make a move at the specified position.

        Validates the move against game state and board constraints,
        updates the board, and checks for win/draw conditions.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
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

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue playing, toggle to the next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Clears the board, resets history, winner, and current status
        while preserving the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A matrix representing the current state of the board.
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
        """Get the winner of the game if applicable.

        Returns:
            The winning player if the game was won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A list of all moves made in the current game.
        """
        return self._history.copy()  # Return a shallow copy to prevent external mutation