"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, detects wins/draws, and maintains
    the game history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The size of the square board (must be >= 1). Default is 15.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified location.

        Validates the move according to the game rules and updates the game state
        accordingly.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out-of-bounds or cell occupied).
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if move is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            winner = self._current_player
            self._winner = winner
            # Set status based on winner
            if winner == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
        elif self._board.is_full():
            # Board is full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue playing, toggle to the other player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        The board is cleared, history is cleared, winner is set to None,
        status is set to IN_PROGRESS, and current player is set to first player.
        """
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a list of lists.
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
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has ended in a win.

        Returns:
            The winning Player if the game was won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history list.
        """
        # Return a copy to prevent modification of internal history
        return self._history.copy()