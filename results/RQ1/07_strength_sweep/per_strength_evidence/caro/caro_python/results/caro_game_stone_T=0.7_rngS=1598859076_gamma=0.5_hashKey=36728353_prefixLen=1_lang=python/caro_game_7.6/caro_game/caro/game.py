"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine for the Caro game logic.

    This class manages the complete game lifecycle including:
    - Tracking current player and game status
    - Validating moves and applying rules
    - Managing game history
    - Resetting game state
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15)
            first_player: Player to start (default X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player.

        Args:
            row: Row index of the move
            col: Column index of the move
            
        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is invalid (out of bounds or occupied)
        """
        # Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player (game ends)
        else:
            # Not a winning move, check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do not change player (game ends)
            else:
                # Game continues, swap current player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset game to initial state."""
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state.

        Returns:
            Deep copy of the board grid
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get current active player.

        Returns:
            Player whose turn it currently is
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            Current game Status
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if the game ended in win.

        Returns:
            Winning Player if the status indicates a win, otherwise None
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get game move history.

        Returns:
            Shallow copy of the list of moves
        """
        return self._history[:]