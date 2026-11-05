"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine that orchestrates turns, validates moves, and manages state.

    The game follows these rules:
    - Players alternate turns (X starts first by default)
    - A move is valid only if:
        1. Game is IN_PROGRESS
        2. Coordinates are within board boundaries
        3. Cell is empty
    - After each move, win/draw conditions are checked
    - Wins occur when a player gets 5 or more contiguous stones in any direction
    - Draws occur when board is full with no winner
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: Which player starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        Args:
            row: The row coordinate where the move is to be made.
            col: The column coordinate where the move is to be made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied cell).
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player - game ends here
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue game - toggle player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset the board
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear move history
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the current state of the board.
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
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if game has ended in victory.

        Returns:
            The winner if game is won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list of Move objects recording all moves in order.
        """
        return self._history.copy()