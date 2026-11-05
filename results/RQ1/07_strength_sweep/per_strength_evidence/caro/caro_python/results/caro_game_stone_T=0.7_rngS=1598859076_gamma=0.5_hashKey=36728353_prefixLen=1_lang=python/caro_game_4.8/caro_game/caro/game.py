"""Engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state tracking.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core engine for Caro game logic.

    This class manages the game state, validates moves according to Caro rules,
    determines game outcome, and maintains move history.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who makes the first move (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        # Validation order is critical and strictly enforced
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when game is over")

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are out of bounds")

        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place stone on an occupied cell")

        # All validations pass, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected, set appropriate status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player (game ends here)
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
            self._winner = None
        else:
            # Game continues, toggle player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, resets status to IN_PROGRESS,
        and restores the starting player.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is making the next move.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if any.

        Returns:
            The winning player (Player.X or Player.O) if the game was won,
            or None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list of all moves made in the current game.
        """
        return self._history.copy()