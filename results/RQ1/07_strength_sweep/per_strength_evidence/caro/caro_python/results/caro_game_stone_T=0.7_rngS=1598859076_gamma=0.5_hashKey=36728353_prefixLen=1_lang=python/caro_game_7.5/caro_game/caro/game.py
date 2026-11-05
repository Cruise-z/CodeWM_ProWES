"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game logic engine for Caro.

    This class manages the complete game lifecycle including board operations,
    move validation, turn management, win detection, and state tracking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board size (default 15 for standard game).
            first_player: Player to start the game (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a move for the current player.

        Args:
            row: Target row coordinate.
            col: Target column coordinate.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is not occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Play the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update winner and status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player (game is over)
        else:
            # Not a winning move, check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do not change player (game is over)
            else:
                # Game continues, swap current player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board.

        Returns:
            A 2-D list representing the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is making the next move.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get current game status.

        Returns:
            One of Status.IN_PROGRESS, Status.X_WON, Status.O_WON, Status.DRAW.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get winning player if the game ended in win.

        Returns:
            Winning Player (Player.X or Player.O) if the status indicates a win,
            None if the status is not a winning state.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves in chronological order.
        """
        return self._history[:]