"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main engine for managing Caro game state and rules.

    This class orchestrates the game lifecycle including:
    - Validating moves according to priority
    - Updating board state
    - Detecting wins and draws
    - Managing player turns and game history
    - Resetting the game to initial conditions

    Attributes:
        _board: The game board representing current state
        _current_player: The player whose turn it is
        _first_player: The player who started the game
        _status: Current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        _winner: The winning player, if any; None otherwise
        _history: Sequence of all moves made in the game
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Defaults to 15.
            first_player: The player to start. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified position.

        The method enforces the following validation order:
        1. If game is over (not IN_PROGRESS), raise GameOverError
        2. If coordinates are out of bounds, raise InvalidMoveError
        3. If cell is occupied, raise InvalidMoveError
        4. Otherwise, play the move and check win/draw conditions

        Args:
            row: The row index of the move.
            col: The column index of the move.

        Raises:
            GameOverError: If game has already ended (won or drawn)
            InvalidMoveError: If move is out of bounds or cell is occupied
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game has ended
            return

        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player since game continues
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial conditions.

        Clears the board, resets history, and restores initial game state.
        The starting player is preserved.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player, or None if game hasn't ended in win.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of all moves that have been played.

        Returns:
            A shallow copy of the history list.
        """
        return self._history.copy()