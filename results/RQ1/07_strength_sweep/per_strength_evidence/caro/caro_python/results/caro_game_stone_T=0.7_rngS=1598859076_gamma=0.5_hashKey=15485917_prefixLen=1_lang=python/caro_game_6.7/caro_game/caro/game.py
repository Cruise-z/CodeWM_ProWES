"""Orchestration engine for the Caro game.

This module implements the core CaroGame class that manages game state,
validates moves, handles turn logic, and determines wins/draws.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates the game by managing game state, validating moves,
    handling turn logic, and detecting wins or draws.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player.

        The method follows strict validation precedence:
        1. Check if game is over (raise GameOverError if so)
        2. Check if move is within bounds (raise InvalidMoveError if not)
        3. Check if cell is occupied (raise InvalidMoveError if so)
        4. Update board, record history, check for win/draw

        Args:
            row: The row index where the stone will be placed.
            col: The column index where the stone will be placed.

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or the cell is occupied.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the board to empty, clears history, resets game status to IN_PROGRESS,
        and returns the current player to the first player.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player (Player.X or Player.O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (Status.IN_PROGRESS, Status.X_WON, etc.).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if a win occurred,
            None if the game is ongoing or a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the current game.

        Returns:
            A list of all Move objects recorded so far.
        """
        return self._history[:]