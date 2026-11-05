"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state
transitions, move validation, turn handling, win/draw detection, and history
management according to the established rules and protocols.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, enforces validation
    rules, and determines win/draw conditions according to the Caro game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the given parameters.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the given coordinates.

        This method handles the entire process of executing a move, including
        validation, board update, win/draw detection, and player switching.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a game that has ended")

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are out of bounds")

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot move to an already occupied cell")

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't change player since game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board, resets history, and restores the starting
        conditions of the game, including the first player and status.
        """
        # Reinitialize the board
        self._board = Board(self._board._size)
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A matrix representation of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if the game has been won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the list of all moves made in the game.

        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()