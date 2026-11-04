"""
Engine implementation for the Caro game.

This module implements the CaroGame class, which serves as the primary
orchestrator for managing game state, validating moves, and determining
game outcomes. The class enforces the correct order of validation checks
and handles state transitions appropriately.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the main game engine for the Caro game.

    This class orchestrates game state management, move validation,
    win/draw detection, and player turns. It provides a clean interface
    for interacting with the game while ensuring all game rules are properly
    enforced.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the given parameters.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        This method implements the core game logic for making moves.
        The validation order is strictly enforced:
        1. Check if the game is over (raises GameOverError if so)
        2. Check if the position is within bounds (raises InvalidMoveError if not)
        3. Check if the cell is empty (raises InvalidMoveError if not)

        If all validations pass, the board is updated and the state is checked
        for wins or draws.

        Args:
            row: The row coordinate of the desired move.
            col: The column coordinate of the desired move.

        Raises:
            GameOverError: If the game has already ended (won or draw).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a game that has ended.")

        # Validate position is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(
                f"Move position ({row}, {col}) is outside the board boundaries."
            )

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(
                f"Cell ({row}, {col}) is already occupied."
            )

        # Apply the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player as game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Switch players
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        This method clears the board, resets the game state, and prepares
        the game for a new round. The current player is restored to the
        first player, and the winner is cleared.
        """
        self._board = Board(15)  # recreate with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid representing the current game state.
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
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if the game has been won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history of the current game.

        Returns:
            A shallow copy of the list of moves played so far.
        """
        return self._history.copy()