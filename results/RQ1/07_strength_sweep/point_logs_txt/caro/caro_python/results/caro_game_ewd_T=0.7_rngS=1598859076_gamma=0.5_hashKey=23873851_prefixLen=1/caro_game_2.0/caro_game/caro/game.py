"""Orchestration engine for the Caro (Gomoku) game.

This module implements the CaroGame class, which serves as the central
engine for managing game state, validating moves, and handling game logic
such as turn management, win detection, and game resets.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages the game board, player turns, move validation, win/draw detection,
    and game state transitions. The game follows standard Caro rules where
    players take turns placing stones, and the first to get five in a row wins.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validates the move according to Caro rules and updates game state
        accordingly. The validation precedence is strict:
        1. If game is not in progress, raise GameOverError
        2. If coordinates are out of bounds, raise InvalidMoveError
        3. If cell is occupied, raise InvalidMoveError
        4. Otherwise, place the stone, update history, and check win/draw

        Args:
            row: Row index for the move.
            col: Column index for the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # 1. Check if game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed - make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player - winner keeps playing
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets history, winner, and status to initial values.
        The first player remains the same as when the game was initialized.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a nested list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current Status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has ended in a win.

        Returns:
            The winning Player if the game ended in a win, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history of the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()