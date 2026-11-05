"""Orchestration engine for the Caro game."""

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
    """Orchestrates the Caro game state, moves, and win/draw detection."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player to go first. Defaults to Player.X.
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: Optional['Player'] = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified location.

        Validates the move against game rules and updates the game state accordingly.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player when game ends
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue playing, toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional['Player']]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid as a nested list.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """Get the player whose turn it currently is.

        Returns:
            The Player who is to move next.
        """
        return self._current_player

    def status(self) -> 'Status':
        """Get the current status of the game.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional['Player']:
        """Get the winner of the game, if any.

        Returns:
            The winning Player if the game has ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List['Move']:
        """Get the move history.

        Returns:
            A shallow copy of the list of Moves made in the game.
        """
        return self._history.copy()