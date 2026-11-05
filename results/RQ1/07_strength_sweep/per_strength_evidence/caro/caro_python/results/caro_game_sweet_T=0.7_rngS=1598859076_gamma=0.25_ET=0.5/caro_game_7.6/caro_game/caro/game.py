"""Game engine for the Caro game responsible for orchestration and state management."""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state, moves, and win/draw conditions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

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
        """Make a move at the specified position.

        Validates the move according to strict precedence:
        1. First check if the game is already over. If so, raise GameOverError.
        2. Then check if the coordinates are within bounds. If not, raise InvalidMoveError.
        3. Then check if the cell is empty. If not, raise InvalidMoveError.
        4. After validation, update the board state by placing the player's stone,
           record the move, update history, and check for win/draw conditions.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game state is not IN_PROGRESS.
            InvalidMoveError: If the move is out of bounds or attempts to occupy
                              a non-empty cell on an IN_PROGRESS game.
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move coordinates (bounds & cell availability)
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move - update board state directly
        self._board.set_cell(row, col, self._current_player)

        # Record move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set game state for win
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do Not toggle player, end game here
            return

        # Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues - toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid represented as a matrix.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player who is to make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current State of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won the game, if applicable.

        Returns:
            The winning Player if the game state represents a win ('X_WON' or 'O_WON'),
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game so far.

        Returns:
            A shallow copy of the history list containing previous moves.
        """
        return self._history.copy()