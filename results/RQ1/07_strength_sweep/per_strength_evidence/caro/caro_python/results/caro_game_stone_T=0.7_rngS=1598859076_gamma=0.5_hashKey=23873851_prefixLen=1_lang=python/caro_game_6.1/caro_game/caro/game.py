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

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a board and starting player.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against game state and board constraints,
        updates the board, checks for win/draw conditions, and records history.

        Raises:
            GameOverError: If the game is already over (X_WON, O_WON, or DRAW).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.

        Note:
            If a win is detected, the player does not switch and the win is recorded.
            If the board fills without a win, it's a draw.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Switch to next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Resets the board to all None cells, clears the move history,
        resets the current player to the first player, and sets the
        status back to IN_PROGRESS. The winner is cleared.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional["Player"]]]:
        """Return a snapshot of the current board state.

        Returns:
            A deep copy of the current grid as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The Player (X or O) who is to move.
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current game status.

        Returns:
            Status indicating game state (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the player who won, if the game has ended in a win.

        Returns:
            Player who won, or None if the game is incomplete or is a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return a list of all moves played in the current game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()