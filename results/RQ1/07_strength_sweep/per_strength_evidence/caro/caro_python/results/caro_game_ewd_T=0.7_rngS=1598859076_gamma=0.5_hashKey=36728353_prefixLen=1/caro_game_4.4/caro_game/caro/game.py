"""Engine implementation for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro logic.

    Orchestrates game state updates, validation, turn management, and win/draw
    detection. Maintains board, history, and current player information.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default is 15).
            first_player: The player who goes first (default is X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Enforces validation precedence:
        1. Check if the game is already over (raise GameOverError)
        2. Check if coordinates are within bounds
        3. Check if the cell is empty
        On successful validation, update the board, record the move,
        check for a win or draw condition, and advance the turn.

        Args:
            row: The row coordinate to place the stone.
            col: The column coordinate to place the stone.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player since game has ended
        elif self._board.is_full():
            self._status = Status.DRAW
            # Do not change player since game has ended
        else:
            # Toggle player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and restores initial game settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is making the next move."""
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win, otherwise None."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history."""
        return self._history.copy()