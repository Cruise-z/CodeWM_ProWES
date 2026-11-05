"""Game engine for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine for playing Caro (Five-in-a-Row) games.

    This class manages the complete game lifecycle including:
    - Game state tracking (board, players, status)
    - Move validation and application
    - Win/draw condition detection
    - Game reset functionality
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width and height (default 15)
            first_player: Player to start the game (default Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Args:
            row: Row index (0-based)
            col: Column index (0-based)

        Raises:
            GameOverError: If the game has already ended (win or draw)
            InvalidMoveError: If the move is invalid (out of bounds or occupied)
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Step 4: Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game state for a win
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player because winner is already determined
            return

        # Step 5: Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 6: Switch to the other player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, resets status to IN_PROGRESS,
        and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state.

        Returns:
            A deep copy of the board grid as a 2D list
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The current active player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning player (Player.X or Player.O) if the game was won,
            None if the game is ongoing or ended in a draw
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves (as Move objects)
        """
        return self._history.copy()