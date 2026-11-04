"""
Engine implementation for the Caro game.

This module implements the CaroGame class, which orchestrates the game state
transitions, move validation, and win/draw detection according to the rules
of the Caro game.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, and determines
    when a game has ended with a win or draw.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the given board size and first player.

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
        """Make a move at the given coordinates.

        This method handles the full game logic for making a move,
        including validation, board updates, win/draw detection, and
        updating game state.

        Args:
            row: The row coordinate for the move.
            col: The column coordinate for the move.

        Raises:
            GameOverError: If the game has already ended (won or draw).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Check if the game is over before proceeding with any validations
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate the coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # If all validations pass, make the move
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check if the current player has won
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            return  # Don't toggle player if game is over
        
        # Check if the board is full (draw condition)
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # If no win or draw, toggle to the next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board, resets history, and prepares a
        new game with the same first player.
        """
        # Reinitialize the board
        self._board = Board(15)  # Default size
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game state (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if the game has been won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()