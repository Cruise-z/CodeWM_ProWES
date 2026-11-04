"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and moves.

    This class handles game validation, state transitions, and
    maintaining the game history.
    """

    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Default is 15.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move by the current player.

        The method enforces validation precedence:
        1. Game status check (GameOverError if not IN_PROGRESS)
        2. Bounds check (InvalidMoveError if out-of-bounds)
        3. Cell occupancy check (InvalidMoveError if occupied)

        On success, the board is updated, the move is added to history,
        and win/draw conditions are checked.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # Check if game is over before any other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X 
                else Status.O_WON
            )
            self._winner = self._current_player
            # Do not toggle player when game ends in win
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn if game continues
            self._current_player = (
                Player.O if self._current_player == Player.X 
                else Player.X
            )

    def reset(self) -> None:
        """Reset the game to its initial state.

        The board becomes empty, history is cleared, and game status
        is set back to IN_PROGRESS with the first player starting again.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the internal board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player who is to make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The player who won the game (X_WON or O_WON) or None if still in progress
            or if it's a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made so far.

        Returns:
            A shallow copy of the move history.
        """
        return self._history[:]