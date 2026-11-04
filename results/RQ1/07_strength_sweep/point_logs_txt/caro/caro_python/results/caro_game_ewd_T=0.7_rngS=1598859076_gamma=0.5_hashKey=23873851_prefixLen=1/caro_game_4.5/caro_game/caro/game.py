"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, detects wins/draws, and maintains
    the game history. The game follows standard rules for Caro (Five-in-a-row).

    Attributes:
        _board: The game board.
        _current_player: The player whose turn it is currently.
        _first_player: The player who started the game.
        _status: Current game state.
        _winner: Player who won the game, if applicable.
        _history: Ordered record of all moves played.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initializes a new CaroGame.

        Args:
            size: Board dimension (must be >= 1). Defaults to 15.
            first_player: Player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at (row, col).

        Enforces validation precedence:
        1. If game is already over (status != IN_PROGRESS), raises GameOverError.
        2. If (row, col) is out-of-bounds, raises InvalidMoveError.
        3. If (row, col) is already occupied, raises InvalidMoveError.
        On success:
        - Places the stone.
        - Records the move.
        - Checks for win or draw conditions.
        - Advances to next player (if still in progress).
        
        Raises:
            GameOverError: When trying to move after game completion.
            InvalidMoveError: When the move violates game rules (out of bounds or occupied).
        """
        # Check game state first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check occupancy
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Don't toggle player; game ends here
        elif self._board.is_full():
            # Board full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue game; toggle to next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game state to initial conditions.

        Clears board, history, resets game status to IN_PROGRESS,
        and resets current player to first player.
        """
        # Reset board to empty state
        self._board = Board(self._board.size)
        # Clear history
        self._history.clear()
        # Reset game state
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Restore starting player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a snapshot of the current board state.

        Returns:
            A deep copy of the current grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player whose turn it currently is.

        Returns:
            Player.X or Player.O
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current game status.

        Returns:
            Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the player who won the last game, if applicable.

        Returns:
            Player.X or Player.O if someone has won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns the move history.

        Returns:
            A new list with copies of all Moves played so far.
        """
        # Return a shallow copy of history list (contents are immutable)
        return self._history.copy()