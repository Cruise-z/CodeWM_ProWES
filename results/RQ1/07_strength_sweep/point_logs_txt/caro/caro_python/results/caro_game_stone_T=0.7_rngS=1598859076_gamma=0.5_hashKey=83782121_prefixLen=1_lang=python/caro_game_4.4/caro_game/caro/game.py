"""Orchestration module for the Caro game engine."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Caro game engine orchestrating turns, validation, and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with a board of given size and first player.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who goes first (default is Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        The move is validated according to strict precedence:
        1. First, check if the game is over (raise GameOverError if so)
        2. Then check if coordinates are within bounds (raise InvalidMoveError if not)
        3. Then check if the cell is empty (raise InvalidMoveError if not)
        4. Finally, if valid, update the board, track history, and determine outcome

        Args:
            row: The row coordinate to make a move at.
            col: The column coordinate to make a move at.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All checks passed - make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player - win condition ends the game
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if applicable.

        Returns:
            The winning player if the status is X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of Moves.
        """
        return self._history.copy()