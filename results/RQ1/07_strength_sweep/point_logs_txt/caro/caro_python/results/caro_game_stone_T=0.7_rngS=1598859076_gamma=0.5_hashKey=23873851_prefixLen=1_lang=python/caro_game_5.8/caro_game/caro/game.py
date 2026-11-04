"""Orchestration engine for the Caro game."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates moves, validates input, handles game state transitions."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a board and first player.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against game state and board constraints,
        updates the board, and checks for win/draw conditions.

        Raises:
            GameOverError: When the game has ended (X_WON, O_WON, or DRAW).
            InvalidMoveError: When the move is invalid (out-of-bounds or
                occupied cell).

        Args:
            row: Target row index.
            col: Target column index.
        """
        # Validation precedence: First, ensure game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
            # Do NOT toggle player; the win is final
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue playing; toggle to next player
            self._current_player = (
                Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Board is cleared, history is cleared, game state is set to
        IN_PROGRESS, winner is cleared, and current player is set to
        the original first player.
        """
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Clear history and winner
        self._history.clear()
        self._winner = None
        # Restore initial state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board.

        Returns:
            A new list-of-lists representing the current state of the
            underlying board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game state.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winning player, if applicable.

        Returns:
            Player who won the game, or None if the game is
            IN_PROGRESS or DRAW.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a snapshot of all moves played so far.

        Returns:
            A new list with copies (shallow) of all Moves played in
            the current game.
        """
        # Return a shallow copy of history
        return self._history.copy()