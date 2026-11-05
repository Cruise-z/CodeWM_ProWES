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
        1) If status != IN_PROGRESS: raise GameOverError before any other check
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError

        On success:
        - board.set_cell(row, col, _current_player)
        - append Move(row, col, _current_player) to history
        - call rules.has_five_or_more
        - if True, set status to X_WON/O_WON, set _winner, and do not toggle player
        - else, if board.is_full(): set status to DRAW
        - else, toggle _current_player and leave status IN_PROGRESS

        Args:
            row: The row coordinate where the move is to be made.
            col: The column coordinate where the move is to be made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or the cell is occupied.
        """
        # Validate: Game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Move is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game is now over
        else:
            # Not a win, check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue game, toggle player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and status,
        and restores the first player as the current player.
        """
        # Reset the board
        self._board = Board(self._board.size)
        # Clear game history
        self._history.clear()
        # Reset game state
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the internal board representation.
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
        """Get the winning player if the game has ended in a win.

        Returns:
            The winner player if the status is X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of Move objects.
        """
        return self._history.copy()