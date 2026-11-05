"""
Engine implementation for the Caro game.
This module provides the CaroGame class responsible for orchestrating
the game state, enforcing rules, and handling player turns.
"""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Represents the Caro game engine.
    
    This class orchestrates game state changes, enforces turn-based rules,
    and handles game termination conditions such as wins and draws.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.
        
        Args:
            size: The size of the board (default 15 for standard Caro).
                  Must be positive.
            first_player: The player who goes first (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.
        
        This method implements the full game rule logic:
        1) validates that the game is still in progress
        2) validates that coordinates are within bounds
        3) validates that cell is empty
        4) makes the move if valid
        5) checks for wins or draw conditions
        
        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.
            
        Raises:
            GameOverError: If the game has already ended (won or draw).
            InvalidMoveError: If the move is outside the board or on an occupied cell.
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

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        
        # Track the move in history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for victory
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
        
        This method clears the board, resets history, and restores
        the starting player and status.
        """
        # Recreate the board
        self._board = Board(self._board.size)
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the board grid.
        
        This provides a deep copy of the board so external code
        can observe state without affecting the actual game.
        
        Returns:
            A 2D list representing the board grid.
        """
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player
    
    def status(self) -> Status:
        """Get the current game state.
        
        Returns:
            The current game status (Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """Get the winning player if the game has ended in a win.
        
        This should only be accessed if the status is either Status.X_WON or Status.Y_WON.
        
        Returns:
            The winning player (Player.X or Player.O) if game is won, otherwise None.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Get a copy of all moves made in the game.
        
        This provides access to game history for review or replay purposes.
        
        Returns:
            A list of all Move objects in the sequence they were made.
        """
        # Return a copy of history
        return list(self._history)