"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state transitions and rule validation."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the CaroGame with a board and starting player.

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

        Validates the move according to game rules and updates the game state.
        The validation precedence is strict:
        1) Check if game is already over (GameOverError)
        2) Check if move is within bounds (InvalidMoveError)
        3) Check if cell is empty (InvalidMoveError)

        If all validations pass:
        - Update the board
        - Add to history
        - Check for win
        - Update status or switch players accordingly

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # 1) Validate game state
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win condition met - update state but do not switch players
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full - draw
            self._status = Status.DRAW
        else:
            # Continue playing - switch players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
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
            The current player (X or O).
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
            The winning player (X or O) if the game was won,
            or None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()