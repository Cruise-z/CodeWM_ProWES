"""Orchestration engine for the Caro game."""

from typing import List, Final

from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine coordinating Caro game logic including turns, validation, win detection, and reset functionality.

    This class manages the game's state transitions, player turns, move validation, win/draw detection,
    and history tracking according to the rules of Caro (Five in a Row).
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.

        Raises:
            ValueError: If size is less than 1.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Player = first_player
        self._first_player: Final[Player] = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified coordinates.

        Validation precedence is strictly enforced:
        1) If game status is not IN_PROGRESS, raise GameOverError
        2) If coordinates are out-of-bounds, raise InvalidMoveError
        3) If cell is occupied, raise InvalidMoveError
        On successful execution, update board, history, check for win/draw, then toggle player.

        Args:
            row: The row index where the move is attempted.
            col: The column index where the move is attempted.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate that cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed. Make the move.
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check if the move results in a win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle current player since game has ended
            return

        # No win. Check if the game is a draw.
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues. Toggle the player for the next move.
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears all history, resets the board, clears winner, restores initial player turn, and resets the game status to IN_PROGRESS.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Return a snapshot of the current board state.

        Returns:
            A two-dimensional list reflecting the game's current board configuration.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it is currently.

        Returns:
            The player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current game status indicating whether it's ongoing, won, or drawn.
        """
        return self._status

    def winner(self) -> Player | None:
        """Return the winning player, if any.

        Returns:
            The player who won the game if the game has ended in a win; otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the move history for the game.

        Returns:
            A shallow copy of the list containing the sequence of all valid moves made so far.
        """
        return self._history[:]