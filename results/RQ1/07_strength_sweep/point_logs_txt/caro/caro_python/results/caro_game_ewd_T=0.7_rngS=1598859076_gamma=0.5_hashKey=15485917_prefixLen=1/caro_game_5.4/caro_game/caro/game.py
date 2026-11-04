"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game state including the board, current player,
    game status, and move history. It orchestrates the turn sequence and
    enforces game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game (Player.X or Player.O).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified position.

        The method enforces validation precedence:
        1. Check if the game is over, raise GameOverError if so
        2. Check if position is within bounds
        3. Check if cell is empty
        On success, the cell is set, the move is added to history, and
        win/draw conditions are checked.

        Args:
            row: The row index where the stone is to be placed (0-based).
            col: The column index where the stone is to be placed (0-based).

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or occupies an
                              existing stone.
        """
        # Check if game is over before performing any other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition after placing the stone
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue playing - toggle to the next player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        The board is emptied, the history is cleared, the current player
        resets to the first player, and the status becomes IN_PROGRESS.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            Deep copy of the current board's grid representation.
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
            The current state of the game (e.g., IN_PROGRESS, X_WON).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The player who has won (Player.X or Player.O), or None if
            the game is not yet won (or drawn).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made so far.

        Returns:
            A shallow copy of the history list containing Move objects.
        """
        return self._history[:]