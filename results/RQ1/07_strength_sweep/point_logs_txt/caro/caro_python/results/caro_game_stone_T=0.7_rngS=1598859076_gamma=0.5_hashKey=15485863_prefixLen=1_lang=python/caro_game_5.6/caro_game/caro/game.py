"""Orchestration module for the Caro game engine."""

from typing import List, Final
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The CaroGame engine orchestrates the gameplay.

    This class handles:
    - Game state management (current player, board, status, winner, history)
    - Move validation with proper precedence
    - Win/draw condition detection
    - Game reset functionality
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Default is 15.
            first_player: The player who goes first. Default is Player.X.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Final[Player] = first_player
        self._first_player: Final[Player] = first_player
        self._status: Final[Status] = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: Final[List[Move]] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Cell is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and update status
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Switch to other player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the initial state.
        """
        # Reset the board
        self._board = Board(15)  # Reset to default size
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear move history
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
        """Get the winning player if the game has ended in victory.

        Returns:
            The winner if game is ended in victory, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list containing all moves made in the game.
        """
        return self._history.copy()