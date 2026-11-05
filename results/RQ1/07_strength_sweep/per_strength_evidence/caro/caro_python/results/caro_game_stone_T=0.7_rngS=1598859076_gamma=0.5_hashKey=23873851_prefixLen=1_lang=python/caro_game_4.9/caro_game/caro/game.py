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
            size: The size of the square board (default is 15).
            first_player: The player to go first (default is Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.

        Validates the move against game state and board constraints,
        updates the board, and checks for win/draw conditions.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # 1) Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed - make the move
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
            # Do not toggle player - game is over
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Clears the board, history, resets the current player to first player,
        and sets the game status back to IN_PROGRESS.
        """
        # Re-initialize board
        self._board = Board(self._board.size)
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional['Player']]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current grid state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current Player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game Status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning Player if game is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()