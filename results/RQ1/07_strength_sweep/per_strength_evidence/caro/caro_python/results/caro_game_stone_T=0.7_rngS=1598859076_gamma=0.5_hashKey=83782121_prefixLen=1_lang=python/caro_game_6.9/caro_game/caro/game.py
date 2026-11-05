"""
Engine implementation for the Caro game.
This module orchestrates game state transitions, move validation,
and turn handling according to the defined rules.
"""

from typing import List, Optional, Tuple

from .board import Board
from .errors import InvalidMoveError, GameOverError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Represents the Caro game engine.
    
    This class orchestrates game state changes, handles moves,
    and validates moves according to game rules.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game.
        
        Args:
            size: The size of the board (default 15).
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
        
        The move is validated according to strict precedence:
        1. First, check if the game is over (raise GameOverError if so)
        2. Then check if coordinates are in bounds (raise InvalidMoveError if not)
        3. Then check if the cell is empty (raise InvalidMoveError if not)
        
        If all validations pass, perform the move:
        - Set the cell on board to current player
        - Record the move in history
        - Check for victory conditions
        - If win, set appropriate status and winner, don't change player
        - If draw, set draw status
        - Else, toggle current player to opponent
        
        Args:
            row: Row coordinate for the move (0-based)
            col: Column coordinate for the move (0-based)
            
        Raises:
            GameOverError: If the game has ended (either won or draw).
            InvalidMoveError: If the coordinates are invalid or occupied.
        """
        # 1. Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Perform the successful move
        self._board.set_cell(row, col, self._current_player)
        
        # Append move to history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for victory
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Don't change player as game is over
            return
                
        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
                
        # Toggle player for next turn
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.
        
        This restores:
        - An empty board
        - Empty move history
        - Game status to IN_PROGRESS
        - Winner to None
        - Current player to the first player
        """
        # Recreate the board to reset all positions
        self._board = Board(self._board._size)
        
        # Reset other game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board.
        
        Returns:
            A 2D list representing the board at current time.
        """
        return self._board.to_matrix()
        
    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The current active player.
        """
        return self._current_player
        
    def status(self) -> Status:
        """Get the current game state.
        
        Returns:
            The current game's status.
        """
        return self._status
        
    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won.
        
        Returns:
            The winning player if the game was won, None otherwise.
        """
        return self._winner
        
    def history(self) -> List[Move]:
        """Get the list of all moves played so far.
        
        Returns:
            A copy of all moves made in the game.
        """
        return self._history.copy()