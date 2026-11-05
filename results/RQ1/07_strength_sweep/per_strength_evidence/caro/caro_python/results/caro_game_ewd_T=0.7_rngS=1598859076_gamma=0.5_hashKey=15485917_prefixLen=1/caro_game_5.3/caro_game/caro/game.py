"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game state, enforces turn logic,
    validates moves, detects wins, and handles game resets.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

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
        1. Check if the game is already over -> raise GameOverError if so
        2. Check if position is within bounds -> raise InvalidMoveError if not
        3. Check if cell is empty -> raise InvalidMoveError if not

        On successful execution:
        - Places the stone on the board
        - Records the move in history
        - Checks for a win condition (5 or more in a row)
        - Updates status accordingly:
            - If win: set status to X_WON or O_WON and set winner
            - If draw: set status to DRAW (when board becomes full)
            - Otherwise: switch player and maintain IN_PROGRESS status

        Args:
            row: The row index where the stone is to be placed (0-based)
            col: The column index where the stone is to be placed (0-based)

        Raises:
            GameOverError: If the game has already ended (status is not IN_PROGRESS)
            InvalidMoveError: If the move is invalid due to out-of-bounds or occupied cell
        """
        # Check if game is over before performing validation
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

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn if game isn't over yet
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Clears the board, resets history, sets the status back to IN_PROGRESS,
        clears any winner, and resets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A nested list representing the current board layout.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player (Player.X or Player.O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The winning player (Player.X or Player.O), or None if still IN_PROGRESS or DRAW.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A shallow copy of the history list containing Move objects.
        """
        return self._history[:]