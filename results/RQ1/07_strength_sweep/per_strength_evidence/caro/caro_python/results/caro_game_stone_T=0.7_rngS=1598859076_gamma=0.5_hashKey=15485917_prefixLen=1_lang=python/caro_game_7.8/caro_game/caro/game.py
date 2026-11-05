"""Orchestration engine for the Caro game.

This module implements the core CaroGame class, which manages game state,
validates player moves, and determines wins/draws.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Core game engine for the Caro game.

    This class manages the game board, player turns, game status, and move
    validation. It ensures proper turn sequencing and win/draw condition
    detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X):
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (size x size). Defaults to 15.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the given position.

        The method performs validation in strict order:
        1. Check if game is already over (GameOverError)
        2. Check if move is within board bounds (InvalidMoveError)
        3. Check if cell is occupied (InvalidMoveError)
        
        On successful validation:
        - Updates the board with current player's stone
        - Records move in history
        - Checks for win condition
        - Updates status and winner if appropriate
        - Otherwise toggles player for next turn

        Args:
            row: The row coordinate where the stone is to be placed.
            col: The column coordinate where the stone is to be placed.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out-of-bounds or occupies an
                              existing stone.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate move is on empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Execute valid move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winning player
            winner = self._current_player
            # Set game status and winner
            self._status = Status.X_WON if winner == Player.X else Status.O_WON
            self._winner = winner
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game with next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to initial state.

        Clear the board, resets history, status, and current player
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            Deep copy of the current board represented as list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player (Player.X or Player.O) whose turn it is.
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
            The winning player (Player.X or Player.O) if a win condition is met,
            None if still in progress or game resulted in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the current game.

        Returns:
            Copy of the history list containing Move objects.
        """
        return self._history[:]