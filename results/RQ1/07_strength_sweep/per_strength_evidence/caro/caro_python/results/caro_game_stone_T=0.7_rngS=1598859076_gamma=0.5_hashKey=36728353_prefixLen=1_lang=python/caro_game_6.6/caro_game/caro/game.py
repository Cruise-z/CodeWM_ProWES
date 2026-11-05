"""Engine implementation for the Caro game.

This module contains the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game engine for Caro (Gomoku).

    Manages the board, players, turn order, and win conditions
    according to Gomoku rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width and height; must be >= 1.
            first_player: Player to start the game; defaults to X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating the board and game state.

        Enforces strict validation order:
        1. Check if the game is already over (raise GameOverError if so)
        2. Validate board boundaries (raise InvalidMoveError if not)
        3. Validate the cell is empty (raise InvalidMoveError if not)
        4. Execute move: place player stone, update state, check for win

        Args:
            row: Target board row.
            col: Target board column.

        Raises:
            GameOverError: If the current status is not IN_PROGRESS.
            InvalidMoveError: If move coordinates are invalid or cell is occupied.
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Process valid move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Win check
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update state for winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player because win is final
            return

        # Draw check
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Proceed to next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset game to initial state.

        Clears the board, history, and restores initial game settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state.

        Returns:
            Deep copy of the board grid as list of list of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get current player who is to make the next move.

        Returns:
            The Player (X or O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            The Status enumeration indicating current state (IN_PROGRESS, etc.).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if the game has ended in win.

        Returns:
            Winning Player if the status is X_WON or O_WON; else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of all recorded moves.

        Returns:
            Shallow copy (list reference) to history; modifications may change
            the internal state.
        """
        return self._history.copy()