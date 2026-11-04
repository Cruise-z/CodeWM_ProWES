"""Orchestration engine for the Caro game.

This module implements the CaroGame class which orchestrates the game state,
validates moves, handles turns, detects wins/draws, and manages the game history.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro (Five-in-a-Row) game.

    This class manages the complete game state, including the board, current player,
    game status, and move history. It handles all game logic according to the
    specified rules and validation precedence.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The size of the square board (default 15)
            first_player: The player who starts the game (default Player.X)
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validates the move according to the game rules and updates the game state.
        Raises exceptions for invalid moves or when the game has ended.

        Args:
            row: The row coordinate where the move is made
            col: The column coordinate where the move is made

        Raises:
            GameOverError: If the game has already ended (win/draw)
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied)
        """
        # Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player as game is over
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle to next player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets game state, history, and winner.
        The first player remains the same.
        """
        # Reinitialize board
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board as a 2D list
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if there is one.

        Returns:
            The winning player if game ended in a win, otherwise None
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history of the current game.

        Returns:
            A shallow copy of the move history list
        """
        return self._history.copy()