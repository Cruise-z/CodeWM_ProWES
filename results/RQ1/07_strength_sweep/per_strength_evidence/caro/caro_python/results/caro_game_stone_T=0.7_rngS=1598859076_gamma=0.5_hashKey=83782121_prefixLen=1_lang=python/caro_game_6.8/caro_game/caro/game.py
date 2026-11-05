"""
Engine implementation for the Caro game.
This module orchestrates game state transitions, move validation,
and win/draw detection according to the established rules.
"""

from typing import List, Optional

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.
    
    This class orchestrates game state changes, handles moves,
    and determines win/draw conditions based on the rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initializes a new Caro game.
        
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
        """Attempts to make a move at the given coordinates.
        
        The move is subject to strict validation precedence:
        1) Game Over: If status is not IN_PROGRESS, raises GameOverError.
        2) Bounds: Coordinates outside board boundaries raise InvalidMoveError.
        3) Occupancy: Placing on an already occupied cell raises InvalidMoveError.
        
        If all validations pass:
        - Sets the cell on board to current player.
        - Records the Move in the history.
        - Checks for victory condition.
        - If player wins, updates status and winner, and DOES NOT switch player.
        - If board is full and no win, sets draw status.
        - Otherwise, continues game by switching players.
        
        Args:
            row (int): The row coordinate to make a move.
            col (int): The column coordinate to make a move.
            
        Raises:
            GameOverError: Raised when attempt is made after game has ended.
            InvalidMoveError: Raised when coordinates are invalid or occupied.
        """
        # Validation 1: Game Over - Check if game has ended
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validation 2: Bounds - Check if coordinates are within board
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validation 3: Occupancy - Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform move: Place stone and update state
        self._board.set_cell(row, col, self._current_player)
        
        # Store move in history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for victory
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            return  # Don't switch player if game ended

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue gameplay - toggle current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Resets the game state to initial conditions.
        
        Clears the board, resets history, winner, and status.
        The current player is reverted to the first player.
        """
        # Recreate the board
        self._board = Board(self._board.size)
        
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a snapshot of the board matrix.
        
        This provides a view into current game state
        without exposing underlying mutable structure.
        
        Returns:
            list[list[Player | None]]: The current game state as a matrix.
        """
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """Returns the player whose turn it currently is.
        
        Returns:
            Player: The current active player.
        """
        return self._current_player
        
    def status(self) -> Status:
        """Returns current game state.
        
        Returns:
            Status: The current game state (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
        
    def winner(self) -> Optional[Player]:
        """Returns the winning player if game was won, else None.
        
        If the status is X_WON or O_WON, returns respective player.
        If status is DRAW or IN_PROGRESS, returns None.
        
        Returns:
            Player | None: The winner if game was won, else None.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """Returns a copy of all moves played in the game.
        
        This provides access to game replay history.
        
        Returns:
            list[Move]: A shallow list of all recorded moves in the game.
        """
        return self._history.copy()