"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state, moves, and rules."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the game with a board and starting player.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validation order is strictly enforced:
        1. If status != IN_PROGRESS: raise GameOverError before any other check
        2. If not board.in_bounds(row, col): raise InvalidMoveError
        3. If not board.is_empty(row, col): raise InvalidMoveError
        On success:
        - Update board with the player's stone
        - Record the move in history
        - Check for win condition
        - If win, set status and winner; do not toggle player
        - Else if board is full, set status to DRAW
        - Else toggle player and keep status IN_PROGRESS

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; proceed with the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player after win
            return

        # No win, check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue game, toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and resets status to IN_PROGRESS.
        Sets current player back to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid.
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
            The current status of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has ended in a win.

        Returns:
            The winning player if game ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()