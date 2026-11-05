"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and determines wins and draws.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Core game engine for the Caro (Five in a Row) game.

    This class manages the game board, player turns, move validation,
    and win/draw condition checking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        The method performs validation in strict order:
        1. Check if the game is already over (GameOverError)
        2. Check if coordinates are valid (InvalidMoveError)
        3. Check if cell is occupied (InvalidMoveError)
        
        On success, the cell is updated, move is added to history,
        and win/draw conditions are checked.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if move is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is already occupied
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

        The board is emptied, move history cleared, game status set to IN_PROGRESS,
        and current player restored to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            Deep copy of the internal board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The player who has won, or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]