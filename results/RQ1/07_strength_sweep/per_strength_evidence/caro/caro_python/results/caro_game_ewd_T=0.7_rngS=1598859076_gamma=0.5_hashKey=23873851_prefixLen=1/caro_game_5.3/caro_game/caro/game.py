"""Orchestration module for the Caro game engine."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main engine class for the Caro game."""

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X,
    ) -> None:
        """Initialize the Caro game with a board and first player.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.

        Validates move legality and updates game state accordingly.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move violates game rules.
        """
        # Check game over condition first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = cast(
                Player, Player.O if self._current_player == Player.X else Player.X
            )

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        This erases all moves, resets the board to empty,
        and reverts the game state back to the starting configuration.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won the game if applicable.

        Returns:
            The winning player (X or O) if the game was won,
            otherwise None if the game hasn't been won yet (or is a draw).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a history of all moves made in this game instance.

        Returns:
            A list of Move objects representing the complete move history.
        """
        # Return a shallow copy to prevent external modification of history
        return self._history.copy()