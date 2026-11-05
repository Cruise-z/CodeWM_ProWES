"""
Orchestrator for the Caro (Gomoku) game.

This module contains the CaroGame class which coordinates the
rules, moves, and game state changes for a Caro match.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from . import rules


class CaroGame:
    """
    Represents a Caro (Gomoku) game instance.

    This class handles game orchestration including:
      - Managing board state
      - Tracking current and starting players
      - Handling move validation and execution
      - Determining game status and outcome
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimension of the board (defaults to 15)
            first_player: The player to make the first move (defaults to Player.X)
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.

        Enforce strict validation order:
          1) If game is not in_progress, raise GameOverError
          2) If coordinates are out of bounds, raise InvalidMoveError
          3) If target cell is occupied, raise InvalidMoveError
          4) On success:
             - Set the cell with the current player
             - Append move to history
             - Check for a winning sequence
              * If won: update status and set_winner, keep currentPlayer
              * Else if board is full: set DRAW and status
              * Else: switch currentPlayer and keep IN_PROGRESS

        Args:
            row: The zero-based row index of the target cell
            col: The zero-based column index of the target cell

        Raises:
            GameOverError: If move attempted after game has finished
            InvalidMoveError: If move is out of bounds or on an occupied cell
        """
        # 1) Validate not gameover
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is already finished")

        # 2) Validate in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")

        # 3) Validate not occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")

        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Evaluate for a winning sequence
        if rules.has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player - game is now over
        elif self._board.is_full():
            # Board is filled with no winner - a draw
            self._status = Status.DRAW
        else:
            # Continue playing -toggle players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This method clears the board, resets history, winner, status,
        and restores first player as the current active player.
        """
        self._board = Board(self._board.size)
        self._history = []
        self._winner = None
        self._status = Status.IN_PROGRESS
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a snapshot of the current board.

        Provides a safe view of the internal grid state.

        Returns:
            Matrix (list of lists) representing current board configuration
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.

        Returns:
            Current active player
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Returns:
            Current game status (inprogress, win, loss, draw)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return the player who has won, if any.

        Should only return non-None for X_WON or O_WON status.

        Returns:
            Player who won, or None if not applicable
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow list-like copy of the history of moves.

        This provides read-only observation of the play sequence.

        Returns:
            Shallow-copy list containing recorded Move records
        """
        return self._history.copy()