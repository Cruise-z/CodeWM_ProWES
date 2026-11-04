"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates game state management including:
    - Move validation and execution
    - Win condition checking
    - Draw condition checking
    - Turn management
    - History recording
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new game instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified coordinates.

        Args:
            row: The row index where the stone is to be placed.
            col: The column index where the stone is to be placed.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Check if game is over before validating the move
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate move is on an empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set winner and update status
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
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the current board's grid.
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
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The winning player if the game status is X_WON or O_WON,
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]