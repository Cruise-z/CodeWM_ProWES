"""
Game engine for the Caro (Five-in-a-row) game.
This module orchestrates game state transitions, move validation,
and win/draw detection according to the game's rules.
"""

from typing import List, Self

from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Orchestrates the game state for a Caro (Five-in-a-row) match."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.
        
        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
            
        Raises:
            ValueError: If the board size is less than 1.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a move by the current player at the specified coordinates.
        
        Applies the game's validation rules in strict precedence:
        1. First, if the game is not in progress, raise GameOverError.
        2. Then, if the coordinates are out of bounds, raise InvalidMoveError.
        3. Then, if the cell is occupied, raise InvalidMoveError.
        4. Otherwise:
           - Update board state by setting cell to current player,
           - Append Move record to history,
           - Check for win condition,
             - On win: update status and winner, but do not toggle player,
             - On no-win: check draw condition,
               - On draw: update status, otherwise
               - Toggle player for next turn, remain IN_PROGRESS.
               
        Raises:
            GameOverError: When attempting to move after game completion.
            InvalidMoveError: When move coordinate is invalid or occupied.
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Check boundary conditions
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Check cell availability
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition immediately
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status and winner
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT switch players when win occurs
            return
        
        # No win -- check draw condition or proceed to next player
        if self._board.is_full():
            self._status = Status.DRAW
        else:
            # Proceed to next player, remain in progress
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Restore the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            A new 2D list containing current board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            The current active Player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.
        
        Returns:
            The current Game Status.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who won the game.
        
        Returns:
            The Player who won, or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get a record of all played moves.
        
        Returns:
            A list of Move objects in chronological order.
        """
        return self._history.copy()