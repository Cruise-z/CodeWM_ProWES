"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine that orchestrates game state and moves."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified position.

        The method follows strict validation precedence:
        1. Check if the game is over, raise GameOverError if so
        2. Check if position is within bounds
        3. Check if cell is empty
        On success, place the stone, check for win/draw condition,
        update history, and transition to next player.

        Args:
            row: The row index where the stone is to be placed (0-based).
            col: The column index where the stone is to be placed (0-based).

        Raises:
            GameOverError: If the current game status is not Status.IN_PROGRESS
            InvalidMoveError: If the move is not valid according to game rules.
        """
        # 1. Check if game is over before checking move validity
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is available to place the stone
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Valid move: update the board
        self._board.set_cell(row, col, self._current_player)
        
        # Record move
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition (after placing the stone)
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set winner and update status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game by switching players
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Clear board cells, history, and reset all state attributes.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player."""
        return self._current_player

    def status(self) -> Status:
        """Get the current game status."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, returns None if game not ended in a win."""
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves."""
        return self._history[:]