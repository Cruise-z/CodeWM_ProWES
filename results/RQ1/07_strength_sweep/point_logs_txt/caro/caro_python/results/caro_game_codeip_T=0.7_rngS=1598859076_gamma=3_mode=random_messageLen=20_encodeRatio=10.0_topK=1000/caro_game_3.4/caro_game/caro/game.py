"""Orchestration engine for the Caro game."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Engine that orchestrates game state transitions, move validation, and win detection."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be >= 1.
                  Defaults to 15 for standard Caro games.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation precedence is strictly enforced:
        1) If status != IN_PROGRESS: raise GameOverError before any other check;
           history/state unchanged.
        2) If not board.in_bounds(row, col): raise InvalidMoveError.
        3) If not board.is_empty(row, col): raise InvalidMoveError.

        On success:
        - Update board cell with current player
        - Append Move to history
        - Check win condition using rules.has_five_or_more
        - If win: set status to X_WON/O_WON, set winner, do NOT toggle player
        - Else if board.is_full(): set status to DRAW
        - Else: toggle current player, keep status IN_PROGRESS

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate that cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed: proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and set status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player after win
            return

        # No win: check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues: toggle current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, resets winner to None, status to IN_PROGRESS,
        and restores the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board matrix.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """Get the winning player, if the game has ended in a win.

        Returns:
            The player who won, or None if the game is still in progress
            or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of Move objects representing game history.
        """
        return self._history.copy()