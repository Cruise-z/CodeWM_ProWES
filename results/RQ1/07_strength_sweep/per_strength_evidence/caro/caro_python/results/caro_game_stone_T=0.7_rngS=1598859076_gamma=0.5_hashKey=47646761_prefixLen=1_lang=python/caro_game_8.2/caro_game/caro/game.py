"""
Orchestrator for the Caro (Gomoku) game.

This module contains the CaroGame class which coordinates the
rules, moves, state changes, and game progression for a Caro match.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from . import rules


class CaroGame:
    """
    Represents a Caro (Gomoku) game instance.

    This class handles game orchestration including:
      - Tracking current game status
      - Managing board updates
      - Enforcing turn alternation
      - Detecting win conditions
      - Recording game history
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame with specified parameters.

        Args:
            size: The dimension of the square board (defaults to 15)
            first_player: The player to begin the game (defaults to Player.X)
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.

        Args:
            row: The zero-based row index of the board position
            col: The zero-based column index of the board position

        Raises:
            GameOverError: If move is attempted after game has finished
            InvalidMoveError: If move is out of bounds or on an occupied cell
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when the game is not in progress.")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds.")
        
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied.")

        # Apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Evaluate for a winning sequence
        if rules.has_five_or_more(self._board, row, col, self._current_player):
            # Update game status and determine the winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT change current_player when there's a winner
            return
        
        # If no win, continue the match
        if self._board.is_full():
            self._status = Status.DRAW
        else:
            # Alternate player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This restores an empty board, clears history, resets the status
        to in_progress, and reverts control to the starting player.
        """
        # Reinitialize board and game properties
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a snapshot of the current game board.

        Provides a safe deep-copy of the board's internal grid for external
        observation purposes while keeping internal integrity protected.

        Returns:
            Current game board as a list-of-lists structure
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.

        Returns:
            Current active player
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Returns:
            Current game status
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return the player who has won, if any.

        A win is indicated either by Status being
          - X_WON (indicating Player.X won)
          - O_WON (indicating Player.O won)

        If Status is not a winning state, None is returned.

        Returns:
            Player who caused the win, or None if not applicable
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow list containing recorded game movements.

        This provides read-only historical information about the match.

        Note:
          Tests may inspect but not alter this list.

        Returns:
            Shallow copy of the current move history
        """
        return self._history[:]  # Returning slice for immutability