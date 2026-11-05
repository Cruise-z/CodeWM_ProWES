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
    
    This class orchestrates game mechanics such as:
    - Turn management
    - Move validation with correct precedence
    - Win/draw detection
    - Game history tracking
    - Game reset capability
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The size of the square board (default 15).
            first_player: The player who goes first (default Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the given coordinates.
        
        The validation order is strictly enforced:
        1. Check if game is over (raises GameOverError if so)
        2. Check if coordinates are within bounds (raises InvalidMoveError if not)
        3. Check if cell is empty (raises InvalidMoveError if not)
        
        If all validations pass:
        - Place stone at (row, col) for the current player
        - Record the move in history
        - Check for win condition
        - If win, update game state and set winner
        - If draw (board is full and no win), set draw status
        - Otherwise, toggle current player
        
        Args:
            row: The row coordinate to make a move at.
            col: The column coordinate to make a move at.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the coordinates are invalid or occupied.
        """
        # Step 1: Validate game is not over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't toggle player as game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.
        
        Clears the board, resets history, winner, and status.
        The current player is restored to the first player.
        """
        # Recreate the board to clear state
        self._board = Board(self._board.size)
        # Reset state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.
        
        Returns:
            A matrix representation of the board.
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
        """Get the winning player if the game has been won.
        
        Returns:
            The winner player if game is over with a win, otherwise None.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """Get the list of all moves played in the game.
        
        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()