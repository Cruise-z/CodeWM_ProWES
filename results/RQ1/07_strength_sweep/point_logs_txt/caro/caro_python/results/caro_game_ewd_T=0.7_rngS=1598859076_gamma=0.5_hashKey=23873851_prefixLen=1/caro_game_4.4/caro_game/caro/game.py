"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state transitions and rule validation.

    The game follows these key rules:
    - Players take turns placing their stones on the board.
    - The first player is X by default.
    - Win condition: five or more stones in a line (horizontal, vertical, or diagonal).
    - Draw condition: board is full with no winner.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes the CaroGame.

        Args:
            size: The size of the square board (must be >= 1). Defaults to 15.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at the specified location.

        Validates the move against all rules and updates the game state accordingly.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move violates any game rule (out-of-bounds or occupied cell).

        Note:
            After a win, subsequent calls to move() will raise GameOverError.
            After a draw, subsequent calls to move() will also raise GameOverError.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player; the game ends here
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue game; toggle to next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game state to its initial configuration.

        This clears the board, resets the move history, sets the current player back
        to the starting player, resets the game status to IN_PROGRESS, and removes any winner.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a snapshot of the current board state.

        Returns:
            A deep copy of the current board represented as a list of lists of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player whose turn it currently is.

        Returns:
            The Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current game status.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the player who won the game, if applicable.

        Returns:
            The winning Player if the game was won (X_WON or O_WON),
            None if the game is still in progress or was a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a snapshot of all moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        # Return a shallow copy to prevent external mutation
        return self._history.copy()