"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the game state,
manages moves, enforces game rules, and handles game transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Represents the Caro game engine.

    This class manages the game state, including the board, current player,
    game status, and move history. It handles move validation, win detection,
    and game resets according to Caro rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a Caro game with the specified parameters.

        Args:
            size: The size of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified coordinates.

        Args:
            row: The row index where the player wants to place a stone.
            col: The column index where the player wants to place a stone.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Rule 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended")

        # Rule 2: Check if move is within board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board boundaries")

        # Rule 3: Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone on an occupied cell")

        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as the game has ended
        else:
            # Check for draw condition
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Game continues, switch player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, and restores
        the starting configuration including the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the winner of the game, if any.

        Returns:
            The winning player if the game has been won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history[:]  # Return a shallow copy