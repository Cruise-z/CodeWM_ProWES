"""Engine implementation for the Caro game.

This module contains the CaroGame class which orchestrates the gameplay,
managing board updates, turn alternation, win detection, and game state.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing gameplay logic and state transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15).
            first_player: The player who goes first (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1) If status != IN_PROGRESS: raise GameOverError before other checks
        2) If not in_bounds: raise InvalidMoveError
        3) If not is_empty: raise InvalidMoveError
        On success:
        - Place stone at (row, col)
        - Record move in history
        - Check for win condition
        - If win: set status to winner's win status, set winner, don't toggle
        - Else if board full: set status to DRAW
        - Else: toggle current player
        """
        # 1) Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when game is not in progress")
        
        # 2) Check if coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Move ({row}, {col}) is out of bounds")
        
        # 3) Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cannot place player {self._current_player} at ({row}, {col}), "
                                 f"cell is already occupied")
        
        # All validations pass, proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player because game is over
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Game continues, alternate players
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is currently making a move."""
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won."""
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history."""
        return self._history.copy()