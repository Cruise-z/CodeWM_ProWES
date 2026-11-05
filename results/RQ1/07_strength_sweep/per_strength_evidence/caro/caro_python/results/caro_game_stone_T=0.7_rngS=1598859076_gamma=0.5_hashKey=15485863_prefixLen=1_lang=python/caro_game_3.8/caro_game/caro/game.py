"""Orchestration module for the Caro game logic."""

from typing import List, Final
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main engine for managing Caro game state and transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player to start the game. Defaults to Player.X.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Final[Player] = first_player
        self._first_player: Final[Player] = first_player
        self._status: Final[Status] = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: Final[List[Move]] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation order is strictly enforced:
        1. If game is not IN_PROGRESS, raise GameOverError
        2. If coordinates are out of bounds, raise InvalidMoveError
        3. If cell is occupied, raise InvalidMoveError
        4. Otherwise, make the move and update game state

        Args:
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game is already over (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Validate game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and set status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game is now over
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do not toggle player since game is now over
            else:
                # Continue game, toggle player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the starting conditions.
        """
        # Reset the board
        self._board = Board(15)  # Using default size
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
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

    def winner(self) -> Player | None:
        """Get the winning player if the game has been won.

        Returns:
            The winner if game is won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()