"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine that orchestrates game state and moves."""

    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be at least 1.
            first_player: The player who starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the given position.

        The method enforces validation precedence:
        1. Check if game is over (GameOverError)
        2. Check if move is within bounds (InvalidMoveError)
        3. Check if cell is empty (InvalidMoveError)
        
        On successful execution:
        - Updates board with player's stone
        - Records move in history
        - Checks for win condition
        - Updates status and winner if needed
        - Advances player turn if game continues

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # Execute move
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            Deep copy of the current board representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if any.

        Returns:
            The winning player if game status is X_WON or O_WON, else None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A shallow copy of the history list.
        """
        return self._history[:]