"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state
transitions, move validation, and win/draw detection according to the rules
of the Caro game.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, and determines when
    the game ends with a win or draw. It strictly follows the validation
    precedence and rule execution order as specified in the design.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the given board size and first player.

        Args:
            size (int): The size of the square board. Defaults to 15.
            first_player (Player): The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the given coordinates.

        This method implements the full game move validation and execution logic
        according to strict precedence:
        1. Check if game is over (raise GameOverError if so)
        2. Check if coordinates are inbounds (raise InvalidMoveError if not)
        3. Check if cell is empty (raise InvalidMoveError if not)
        4. Update board and history
        5. Check for win condition
        6. Check for draw condition
        7. Switch current player if game is still in progress

        Args:
            row (int): The row coordinate of the move (0-based index).
            col (int): The column coordinate of the move (0-based index).

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        This method clears the board, resets history, winner, and status,
        and restores the first player to be the starting player.
        """
        # Reinitialize the board
        self._board = Board(self._board.size)
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            list[list[Player | None]]: A matrix representation of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            Player: The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            Status: The current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has been won.

        Returns:
            Player | None: The player who won, or None if the game is not won.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of all moves played in the game so far.

        Returns:
            list[Move]: A list of all moves made in the current game.
        """
        return self._history.copy()