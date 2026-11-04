"""
Game engine for the Caro (Five-in-a-row) game.
This module orchestrates game state, moves, validation, and win/draw conditions.
"""

from typing import List, Self

from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the game state and game mechanics for Caro."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a move by the current player at the given coordinates.
        
        Args:
            row: The row index where the player wants to place a stone.
            col: The column index where the player wants to place a stone.
            
        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check if the coordinates are within the board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for victory
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on who just moved
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player, since the game is now over
        else:
            # Check for draw (board full)
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Game continues - toggle the current player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            A deep copy of the board grid represented as a 2D list of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            The current active Player (X or O).
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            The current game Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game.
        
        Returns:
            The winning Player if the game ended in a win; otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of all moves made in the game so far.
        
        Returns:
            A list of Move objects in chronological order.
        """
        return self._history.copy()