"""
Engine implementation for the Caro game.
This module orchestrates game state transitions, move validation, and win/draw detection.
"""

from typing import List, Optional

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Manages the state and progression of a Caro game.
    
    This class implements the core game engine responsible for:
    - Tracking board state and player turns
    - Validating moves according to game rules
    - Detecting wins and draws
    - Managing game history and reset behavior
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The number of rows/columns in the square board. Default is 15.
            first_player: The player who goes first. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.
        
        The move is validated according to strict precedence:
        1) First, check if game is over (raise GameOverError if so)
        2) Then check if coordinates are within bounds (raise InvalidMoveError if not)
        3) Then check if cell is empty (raise InvalidMoveError if not)
        
        If all validations pass:
        - Mark the cell with the current player's stone
        - Record the move in the game history
        - Check for win condition
        - If win, set appropriate status and winner
        - If draw, set draw status
        - Otherwise, toggle current player to proceed the game
        
        Args:
            row: The row coordinate to make a move at.
            col: The column coordinate to make a move at.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the coordinates are invalid or cell is occupied.
        """
        # Validation precedence: Game Over Check
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validation precedence: Bounds Check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validation precedence: Occupancy Check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move if validations pass
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't toggle player if someone won
        elif self._board.is_full():
            self._status = Status.DRAW
            self._winner = None
        else:
            # Toggle player and continue game
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.
        
        This method clears the board, resets game history,
        sets the status to IN_PROGRESS, and restores the first player.
        """
        # Reset the board to initial state
        self._board = Board(self._board.size)
        
        # Reset tracking state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.
        
        Returns:
            A matrix representation (list of lists) showing all player stones and None for empty cells.
        """
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player
    
    def status(self) -> Status:
        """Get the current game status.
        
        Returns:
            The current game state (Status.IN_PROGRESS, Status.X_WON, Status.O_WON, or Status.DRAW).
        """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has been won.
        
        Returns:
            The winning player (Player.X or Player.O) if the game was won, None otherwise.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Get the list of all moves played in the game.
        
        Returns:
            A list of all Move objects recorded in the game history.
        """
        return self._history[:]  # Return a copy to prevent external modification