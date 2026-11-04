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

        Validates the move against current game state and applies it.
        Updates the game state accordingly, including win/draw checking and
        player switching.

        Raises:
            GameOverError: When trying to move while game is over.
            InvalidMoveError: When the move violates rules (out-of-bounds,
                              cell occupation).

        Args:
            row: Target row.
            col: Target column.

        Postconditions:
            If successful, adds move to history, sets cell to current
            player. If game ends with win or draw, sets appropriate status
            and winner. Does not switch players after wins (they remain
            the same until reset).
        """
        # 1. Check game state first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner determined, game stops
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board full, game draws
            self._status = Status.DRAW
        else:
            # Continue playing, switch players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state.

        Resets board to empty, history, winner, and status; restores first
        player as current.

        Postconditions:
            - Board is cleared
            - History is cleared
            - Winner set to None
            - Status is IN_PROGRESS
            - Current player restored to first_player
        """
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of current board state.

        Returns:
            Deep copy of current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve current active player.

        Returns:
            Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game status.

        Returns:
            Game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game ended with a win.

        Returns:
            Winning player (X or O) if game was won, None if game
            is in progress, drew, or not started.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve move history.

        Returns:
            A shallow copy of history list.
        """
        # Defensive copy to prevent external mutation
        return self._history.copy()