"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for Caro game orchestration.

    Handles game state, turn management, validation, and win detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15x15).
            first_player: Player to start the game (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player.

        Args:
            row: Target row (0-based index).
            col: Target column (0-based index).

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the position is invalid or out of bounds.
        """
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Check if the position is valid
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 3) Execute move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # 4) Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player because win condition is already met
            return

        # 5) Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # 6) Proceed to next player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board.

        Returns:
            A two-dimensional list representing the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get current active player.

        Returns:
            The player who is to make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            Current game outcome state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if the game has ended in win.

        Returns:
            Winning player if the status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get move history.

        Returns:
            A list of all completed moves in chronological order.
        """
        return self._history[:]