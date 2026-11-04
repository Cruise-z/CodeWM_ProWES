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

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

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
        """Make a move at the specified position.

        Validates the move according to the game rules and updates the game state.
        Raises GameOverError if the game has ended.
        Raises InvalidMoveError if the move is invalid.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.
        """
        # Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player - game is over
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to the initial conditions.

        Resets the board to empty, clears the move history, resets the status
        to IN_PROGRESS, removes the winner, and sets the current player back
        to the first player.
        """
        # Re-initialize board and reset state
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board as a matrix of players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if applicable.

        Returns:
            The winning player (X or O) if the game was won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.

        Returns:
            A shallow copy of the move history.
        """
        # Return a copy to prevent external mutation
        return self._history.copy()