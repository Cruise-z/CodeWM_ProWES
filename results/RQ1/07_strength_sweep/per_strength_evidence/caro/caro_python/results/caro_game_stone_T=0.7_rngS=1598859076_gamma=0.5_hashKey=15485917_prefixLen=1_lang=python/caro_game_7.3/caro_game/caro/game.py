"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages
the game state, enforces validation precedence, handles turn
management, and orchestrates win/draw detections.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game state, including the board, current player,
    game status, and move history. It orchestrates the core game mechanics
    such as move validation, turn management, and win/draw condition checks.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move by the current player at the specified coordinates.

        The method enforces validation precedence:
        1. First checks if the game is over (GameOverError)
        2. Then verifies board boundaries (InvalidMoveError)
        3. Finally ensures cell is empty (InvalidMoveError)

        On successful execution:
        - Updates the board state
        - Records the move in the history
        - Checks for win condition
        - Updates status and winner if needed
        - Otherwise toggles player for the next turn

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid due to:
                - Being outside board boundaries
                - Target cell not being empty
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate empty cell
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
            # Do not toggle player after win
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Resets the board to empty, clears history and winner,
        resets game status, and switches back to the first player.
        """
        self._board = Board()
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board representation.

        Returns:
            A deep copy of the internal board represented as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player who is to make the next move.

        Returns:
            The current player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (e.g. IN_PROGRESS, X_WON, etc.)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if the
            game status is X_WON or O_WON, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the current game.

        Returns:
            A shallow copy of the history list containing Move objects.
        """
        return self._history[:]