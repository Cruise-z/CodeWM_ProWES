"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Caro game engine orchestrating turns, validation precedence, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with a board of specified size and first player.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        The move is validated according to strict precedence:
        1. Check if game is over (raises GameOverError if so)
        2. Check if position is within bounds (raises InvalidMoveError if not)
        3. Check if cell is empty (raises InvalidMoveError if not)
        If all validations pass:
        - Set the cell to current player
        - Record the move in history
        - Check for win condition
        - If win, set status and winner
        - If draw, set status to DRAW
        - Otherwise, toggle current player

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or occupied.
        """
        # Validation precedence
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Process the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as game is over
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player if game is still in progress
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Clears the board, history, and resets game state to IN_PROGRESS.
        The first player remains unchanged.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently active.

        Returns:
            The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player if game ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of moves played so far.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()