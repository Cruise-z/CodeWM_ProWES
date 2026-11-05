"""Game engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the game state, moves, and win conditions."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the game with a board of given size and first player.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player to start the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move according to game rules and updates the game state.
        Raises GameOverError if the game has already ended.
        Raises InvalidMoveError if the move is invalid (out of bounds or occupied).

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: When attempting to move after game has ended.
            InvalidMoveError: When move is out of bounds or cell is occupied.
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move position
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
            # Do not toggle player, game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not toggle player, game is over
            return

        # Game continues, toggle player
        self._current_player = (
            Player.O if self._current_player == Player.X else Player.X
        )

    def reset(self) -> None:
        """Reset the game to initial state.

        Clears the board, resets history, sets status to IN_PROGRESS,
        and restores the first player as the current player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the board grid represented as a 2D list of Players or None.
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
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player if game ended in X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()