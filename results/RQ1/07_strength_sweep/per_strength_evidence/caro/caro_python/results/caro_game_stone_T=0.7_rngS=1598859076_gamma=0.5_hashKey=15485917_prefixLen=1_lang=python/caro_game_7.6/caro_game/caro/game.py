"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and determines wins and draws.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro (Five in a Row) game."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.

        Args:
            size: The dimension of the square board. Must be at least 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempts to place the current player's stone at the specified location.

        The method enforces validation precedence:
        1. First checks if the game is over (GameOverError)
        2. Then verifies board bounds (InvalidMoveError)
        3. Then verifies cell is empty (InvalidMoveError)
        
        On success, the stone is placed and win/draw logic is performed.
        On win, the game status is updated and the winner is set.
        On draw, the game status is updated with Status.DRAW.
        Otherwise, the turn is switched to the other player.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the current game status is not Status.IN_PROGRESS.
            InvalidMoveError: If the specified position is out-of-bounds
                              or already occupied.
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

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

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
            # Toggle player for the next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Resets the game to its initial state.

        The board is emptied, the history is cleared, the current player
        is reset to the first player, the status is set back to IN_PROGRESS,
        and the winner is reset to None.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a deep copy of the current board's state.

        Useful for inspection or external observation.

        Returns:
            A nested list representing the current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the current player's symbol.

        Returns:
            The Player (Player.X or Player.O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current game status.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW) of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winning player, if any.

        The return is only meaningful if the current status is X_WON or O_WON.

        Returns:
            The Player who won (Player.X or Player.O), or None if nobody won.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a shallow copy of the history of moves.

        The returned list contains all Move objects recorded so far in the game.

        Returns:
            The history of moves as Move objects.
        """
        return self._history[:]