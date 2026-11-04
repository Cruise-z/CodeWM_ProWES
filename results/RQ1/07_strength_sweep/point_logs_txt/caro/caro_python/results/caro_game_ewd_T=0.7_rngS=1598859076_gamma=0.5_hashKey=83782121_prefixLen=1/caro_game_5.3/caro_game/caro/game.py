"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state,
handles move validation, turn management, win/draw detection, and history tracking.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.
    
    This class manages the game state, handles moves, enforces validation
    rules, and determines win/draw conditions according to Caro game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new CaroGame instance.
        
        Args:
            size (int): The size of the board (default 15).
            first_player (Player): The player who goes first (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Registers a move at the given coordinates.
        
        This method implements the core game logic:
        1. Validates the game is still in progress.
        2. Checks coordinates are within bounds.
        3. Verifies the cell is empty.
        4. Makes the move on the board.
        5. Checks for wins or draws after the move.
        
        Args:
            row (int): The row coordinate of the move.
            col (int): The column coordinate of the move.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Check if game is over first (validation precedence)
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move on the board
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move in the history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check if the most recent move resulted in a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner
            self._winner = self._current_player
            # Update the status based on who won
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            # Don't change player because game is over
            return

        # Check if the board is now full (draw condition)
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # If the game is still ongoing, toggle the current player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Resets the game state to initial conditions.
        
        This method clears the board, resets history, and restores the 
        initial starting player.
        """
        # Recreate the board to reset all cells to None
        self._board = Board(self._board.size)
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        
        # Clear history
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a snapshot of the board state.
        
        Returns:
            List[List[Player | None]]: A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player whose turn it currently is.
        
        Returns:
            Player: The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Returns the current game status.
        
        Returns:
            Status: The current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Returns the winner if the game has ended in a win.
        
        Returns:
            Player | None: The winning player if game ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a copy of the move history.
        
        Returns:
            List[Move]: A shallow copy of all moves played so far.
        """
        return self._history.copy()