"""Orchestration engine for the Caro game.

This module implements the CaroGame class which manages the game state,
validates moves, handles turns, detects wins/draws, and maintains game history.
"""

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
    """Main game engine for Caro (Five-in-a-Row).

    This class orchestrates the game state, validates moves according to
    strict precedence rules, handles player turns, detects wins/draws,
    and maintains a history of all moves.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        This method validates that:
        1. The game is still in progress
        2. The coordinates are within bounds
        3. The cell is empty
        Then places the stone, checks for win/draw, and updates game state.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Precedence 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Precedence 2: Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Precedence 3: Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player - game is over
        elif self._board.is_full():
            # Board is full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue game, toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and status, and
        restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state (Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if the game ended in a win,
            or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()