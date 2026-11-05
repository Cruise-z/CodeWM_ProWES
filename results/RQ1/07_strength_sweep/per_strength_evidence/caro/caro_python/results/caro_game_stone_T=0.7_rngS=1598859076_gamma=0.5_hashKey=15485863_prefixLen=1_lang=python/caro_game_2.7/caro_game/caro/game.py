"""Orchestration module for the Caro game engine."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The CaroGame engine orchestrates game state transitions and validation.

    This class manages the game board, player turns, move validation, win/draw
    detection, and history tracking according to the canonical nine-move sequence
    and game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation order is strictly enforced:
        1. If status != IN_PROGRESS: raise GameOverError before any other check
        2. If not board.in_bounds(row, col): raise InvalidMoveError
        3. If not board.is_empty(row, col): raise InvalidMoveError

        On success:
        - Update board state
        - Record the move in history
        - Check for win condition
        - If win: set status to X_WON/O_WON, set winner, and do not toggle player
        - Else if draw: set status to DRAW
        - Else: toggle player and leave status IN_PROGRESS

        Args:
            row: The row coordinate where the move is to be made.
            col: The column coordinate where the move is to be made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Step 1: Validate that game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, now execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set winner and status
            self._winner = self._current_player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            # Do not toggle player since game is over
        elif self._board.is_full():
            # It's a draw
            self._status = Status.DRAW
        else:
            # Continue game, toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and status to IN_PROGRESS,
        and restores the first player as the current player.
        """
        self._board = Board(15)  # Reset to default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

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
        """Get the winner of the game, if any.

        Returns:
            The winner if the game has ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A shallow copy of the history list.
        """
        return self._history.copy()