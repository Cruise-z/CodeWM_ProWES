"""Engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional, Tuple
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game engine for Caro game logic.

    This class manages the complete game lifecycle including:
    - Game state tracking (board, players, status)
    - Move validation and application
    - Win/draw condition detection
    - Game reset functionality

    Attributes:
        _board: Internal board representation
        _current_player: Player whose turn it currently is
        _first_player: Player who started the game
        _status: Current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        _winner: Player who won (None if not applicable)
        _history: List of all moves made in the game
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game instance.

        Args:
            size: Board size (default 15 for standard game)
            first_player: Player to start the game (default Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a move attempt at the specified coordinates.

        Validation follows strict precedence:
        1. Check if game is already over (raise GameOverError if so)
        2. Check if coordinates are in bounds (raise InvalidMoveError if not)
        3. Check if cell is empty (raise InvalidMoveError if not)
        4. Apply the move if all checks pass

        Args:
            row: Row coordinate of the move (0-based)
            col: Column coordinate of the move (0-based)

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If move is invalid (out of bounds or cell occupied)
        """
        # Step 1: Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Check if coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Process valid move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game state for win
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do not switch player (game ends here)
            return

        # Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Switch player for ongoing game
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state.

        Restores the board to empty state, clears history, resets status to
        IN_PROGRESS, and restores current player to first player.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a copy of the current board state.

        Returns:
            A 2D list representing the current board state
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently taking a turn.

        Returns:
            The active player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in win.

        Returns:
            Winning player if game ended in win, None otherwise
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the complete move history.

        Returns:
            A list of all Moves made in this game session
        """
        return self._history.copy()