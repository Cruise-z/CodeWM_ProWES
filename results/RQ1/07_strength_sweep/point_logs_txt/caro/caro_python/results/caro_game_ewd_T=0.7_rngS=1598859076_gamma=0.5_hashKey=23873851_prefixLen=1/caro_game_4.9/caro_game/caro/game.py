"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state and logic."""
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with a board and first player.
        
        Args:
            size: Size of the square board (default is 15).
            first_player: Player who starts the game (default is X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified location.
        
        Validates the move against game state and board constraints,
        updates the board and game state accordingly.
        
        Args:
            row: Target row to play.
            col: Target column to play.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move violates any game rule.
        """
        # Check game state before any other validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner determined, game ends
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue game with next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get current state of the board.
        
        Returns:
            A snapshot of the current board as a nested list.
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
            The current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.
        
        Returns:
            Player who won the game or None if no winner.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.
        
        Returns:
            A shallow copy of the move history list.
        """
        # Return a copy to prevent external mutation
        return self._history.copy()