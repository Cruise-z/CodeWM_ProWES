"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and determines wins/draws.
"""

from typing import List, Optional
from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.errors import InvalidMoveError, GameOverError
from caro.rules import has_five_or_more


class CaroGame:
    """Core game engine for the Caro (Five Men's Morris) implementation.

    Handles game state management including player turns, move validation,
    win/draw condition checking, and board updates.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Default is 15.
            first_player: The player starting first. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move by the current player at the specified coordinates.

        The method follows strict validation precedence:
        1. Check if game is over (raise GameOverError if so)
        2. Check if coordinates are valid (raise InvalidMoveError if not)
        3. Check if cell is occupied (raise InvalidMoveError if it is)
        
        On successful execution:
         - Places the stone
         - Records move in history
         - Checks for win condition
         - Updates status and winner if needed
         - Advances player turn (unless game ends)

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # Validate game is in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is not occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Game is a draw
            self._status = Status.DRAW
        else:
            # Continue game with next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        Board is emptied, game status is set back to IN_PROGRESS,
        winner is reset to None, and current player is set back
        to the first player.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a deep copy of the current board's state.

        Allows inspection of the current board layout without direct
        access to the internal data structure.

        Returns:
            Deep copy of the current board (list[list[Optional[Player]]]).
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the current player taking a turn.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Returns:
            The current game status (e.g. IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return winner if any.

        When game status is X_WON or O_WON, returns the winning player.
        Otherwise return None.

        Returns:
            The winning player (Player.X or Player.O) or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow copy of the game moves history.

        Allows inspection of played games without modifying the internal list.

        Returns:
            Copy of the history list (list[Move]).
        """
        return self._history[:]