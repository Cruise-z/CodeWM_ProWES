"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages
the game state, validation precedence, and win/draw condition checks.
"""

from typing import List, Optional
from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates game moves, enforces validation precedence,
    tracks player turns, and determines wins or draws.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new CaroGame.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Executes a single move in the game.

        The method enforces validation precedence:
        1. First checks if the game is already over
        2. Then verifies board boundaries
        3. Then verifies cell is not occupied
        4. Finally executes move and checks for win/draw condition.

        Any error during these validations causes an early termination
        without modifying the state.

        Args:
            row: The destination row index.
            col: The destination column index.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are out-of-bound
                              or the cell is already occupied.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # 4. All validations passed - execute the move
        self._board.set_cell(row, col, self._current_player)
        
        # 4a. Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # 4b. Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # 4c. Toggle player if still in progress
                self._current_player = Player.O if self._current_player == Player.X else Player.X

        # 4d. Add to history
        self._history.append(Move(row, col, self._current_player))

    def reset(self) -> None:
        """Reset the game to initial state.

        Resets the board to empty, clears history, resets winner to None,
        sets game status back to IN_PROGRESS, and resets the current player
        to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns an immutable copy of the current board layout.

        Return:
            Deep copy of the internal board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the current player.

        Return:
            The active Player whose turn is next.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns current game status.

        Return:
            The current State enum indicating overall condition.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns winning player if any.

        Return:
            The Winning Player if Status is X_WON or O_WON;
            None if Status is IN_PROGRESS or DRAW.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns an immutable view of the history.

        Return:
            Copy of the internal list of moves made so far.
        """
        return self._history[:]