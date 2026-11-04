"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state, moves, and win conditions.

    The game follows these rules:
    - Players take turns placing marks (X or O) on a 15x15 grid.
    - The first to place 5 or more stones in a line (horizontally,
      vertically, or diagonally) wins.
    - The game ends in a draw if the board fills without a winner.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a specified board size and first player.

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
        """Execute a move by the current player.

        Validates the move against game state and board boundaries.
        Updates the board, history, and game state accordingly.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds,
                              occupies an occupied cell, etc.).
        """
        # 1) Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to next player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to its initial conditions.

        Restores the board to empty, resets history and winner,
        sets the current player back to the first player,
        and status to IN_PROGRESS.
        """
        # Re-initialize board
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional["Player"]]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A 2D list reflecting the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The Player (X or O) who is to move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game status.

        Returns:
            Status indicating game state (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            Player who won, or None if the game is a draw or in progress.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a snapshot of all moves played so far.

        Returns:
            List of Move objects representing the move history.
        """
        return self._history.copy()  # Return a shallow copy to prevent mutation