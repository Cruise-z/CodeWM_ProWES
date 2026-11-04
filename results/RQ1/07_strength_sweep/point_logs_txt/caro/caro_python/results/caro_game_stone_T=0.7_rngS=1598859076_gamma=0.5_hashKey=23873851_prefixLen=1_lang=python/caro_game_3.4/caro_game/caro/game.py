"""Orchestration engine for the Caro game.

This module implements the CaroGame class which manages the game state,
validates moves, handles turns, detects wins/draws, and maintains game history.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Main game engine for Caro.

    Manages the game state, validates moves, handles turns, detects wins/draws,
    and maintains game history.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who goes first (default Player.X).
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
        Raises exceptions if the move is invalid or the game has ended.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended.")

        # Check if move is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board boundaries.")

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cell is already occupied.")

        # All validations passed - make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets history, sets status to IN_PROGRESS,
        and restores the first player as the current player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player object representing the current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status enum value indicating the current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if the game has ended in a win.

        Returns:
            The Player who won, or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the list of Move objects representing the game history.
        """
        return self._history.copy()