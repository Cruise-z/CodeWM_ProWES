"""Orchestration layer for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .types import Player, Status


class CaroGame:
    """CaroGame orchestrates the game state, moves, and win/draw conditions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Default is 15.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if self._check_win(row, col, self._current_player):
            # Set winner and status
            self._winner = self._current_player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            # Don't toggle player after win
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 7: Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def _check_win(self, row: int, col: int, player: Player) -> bool:
        """Check if placing player at (row, col) results in a win.

        Args:
            row: The row index of the newly placed stone.
            col: The column index of the newly placed stone.
            player: The player who placed the stone.

        Returns:
            True if placing the stone results in a win, False otherwise.
        """
        # Import here to avoid circular dependency
        from .rules import has_five_or_more
        return has_five_or_more(self._board, row, col, player)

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
            A deep copy of the board's grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is.

        Returns:
            The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won.

        Returns:
            The winning player, or None if the game is not yet won.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()