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
            size: The width and height of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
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
        1) If status != IN_PROGRESS: raise GameOverError before any other check
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError

        On success:
        - Place the current player's token at (row, col)
        - Record the move in history
        - Check for a win condition
        - If win: set status to corresponding win status and winner
        - Else if board is full: set status to DRAW
        - Else: switch to the next player

        Args:
            row: The row coordinate where the move is attempted.
            col: The column coordinate where the move is attempted.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or occupied.
        """
        # Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, now execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status based on the current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since the game ends here
        elif self._board.is_full():
            # Board is full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue the game, toggle the player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, winner, and status,
        and restores the first player as the current player.
        """
        # Reset the board and history
        self._board = Board(15)  # Re-initialize with default size
        self._history.clear()
        self._winner = None
        self._status = Status.IN_PROGRESS
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the current board state.

        Returns:
            A 2D list representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Player | None:
        """Return the winning player if the game has ended in a win.

        Returns:
            The winner if game status is X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A list of Move objects representing the history of the game.
        """
        return self._history.copy()  # Return a copy to prevent mutation