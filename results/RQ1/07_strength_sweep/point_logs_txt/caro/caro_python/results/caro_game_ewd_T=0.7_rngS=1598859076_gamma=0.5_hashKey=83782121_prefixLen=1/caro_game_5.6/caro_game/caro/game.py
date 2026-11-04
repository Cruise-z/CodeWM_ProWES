"""
Engine implementation for the Caro game.

This module provides the CaroGame class, which orchestrates the game state,
handles move validation, turn management, win/draw detection, and history
tracking according to the Caro game rules.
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
            size (int): The size of the board (number of rows/columns). 
                Must be >= 1. Defaults to 15.
            first_player (Player): The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.
        
        This method handles the complete game logic for making a move:
        validation checks, board update, win/draw detection, and player 
        turnover.

        Args:
            row (int): The row coordinate of the move.
            col (int): The column coordinate of the move.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Validation precedence
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Process the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            return

        # Check for draw condition
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player if game is still ongoing
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a snapshot of the board grid.
        
        Returns:
            List[List[Optional[Player]]]: A fresh 2D list representing the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player who is currently active.
        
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
        """Returns the winner if the game has ended in a win, otherwise None.
        
        Returns:
            Player | None: The winning player if game is over and there is a winner,
                           otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Returns a copy of the move history.
        
        Returns:
            List[Move]: A shallow copy of all moves made during the game.
        """
        return self._history.copy()