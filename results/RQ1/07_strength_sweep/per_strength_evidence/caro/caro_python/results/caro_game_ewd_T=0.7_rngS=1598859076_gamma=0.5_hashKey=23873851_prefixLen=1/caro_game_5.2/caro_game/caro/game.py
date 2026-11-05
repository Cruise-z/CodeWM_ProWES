"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state transitions and rule validation.

    Manages the game board, turn management, win/draw detection, history,
    and reset functionality.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

        Args:
            size: Board size (must be >= 1). Defaults to 15.
            first_player: Player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at given position.

        Validates the move against all rules and performs necessary actions:
        updates the board, checks win/draw conditions, and manages game state.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move violates any game rule:
                - out-of-bounds positions
                - non-empty cells
        """
        # Check game state first to prevent moves on finished games
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition immediately after the move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner determined, game ends
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue play by switching player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Board becomes empty, history is cleared, game state is set to
        IN_PROGRESS, and the starting player is restored to first_player.
        """
        # Re-initialize board to reset state
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of current board state.

        Returns:
            A deep copy of the current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Status representing the current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game was won.

        Returns:
            Player who won the game or None if game hasn't ended in a win
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve move history.

        Returns:
            A shallow copy of history list.
        """
        # Return a copy to prevent modification of private history list from outside
        return self._history.copy()