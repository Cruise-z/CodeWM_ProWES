"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro (Gomoku).

    Orchestrates game state, validation, turn management, and win/draw detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board. Default is 15.
            first_player: The player who makes the first move. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified position.

        Validation follows strict precedence:
        1. Check if the game is already over (raise GameOverError if so).
        2. Validate board boundaries.
        3. Validate the cell is empty.
        On successful validation, update the board and check for win/draw conditions.

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # 1. Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, now execute the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the game state
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not change player since the game ends here
            return

        # Check for a draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues, change player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, resets status to IN_PROGRESS,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A 2D list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is making the next move.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player if the status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves made in the game.
        """
        return self._history[:]