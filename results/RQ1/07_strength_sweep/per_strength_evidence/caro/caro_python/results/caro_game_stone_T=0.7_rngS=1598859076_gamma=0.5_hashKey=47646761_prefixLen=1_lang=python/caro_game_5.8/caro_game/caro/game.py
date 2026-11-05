"""
CaroGame engine implementing the core gameplay logic.

This module contains the CaroGame class which orchestrates the game state,
manages moves, enforces game rules, and handles game transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Implements the Caro (Gomoku) game mechanics and state management.
    
    This class handles game initialization, player turns, move validation,
    win detection, game status tracking, and reset capabilities.
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The size of the square board. Defaults to 15.
            first_player (Player): The player to make the first move. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []
    
    def move(self, row: int, col: int) -> None:
        """
        Execute a move by the current player at the specified coordinates.
        
        Enforces strict validation precedence:
        1) If game is over, raise GameOverError
        2) If coordinates are out of bounds, raise InvalidMoveError
        3) If cell is occupied, raise InvalidMoveError
        4) Otherwise, place the player's stone and update game state
        
        Args:
            row (int): Row index of the target cell.
            col (int): Column index of the target cell.
            
        Raises:
            GameOverError: If attempted during a completed game.
            InvalidMoveError: If move violates game rules (bounds, occupied cell).
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board boundaries")
        
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Target cell is already occupied")
        
        # Step 4: Execute move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Win check
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player when win condition is met
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue playing, switch player
            self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        Clears the board, resets history, winner, and status.
        Resets current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
    
    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: A deep copy of the board's grid.
        """
        return self._board.to_matrix()
    
    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.
        
        Returns:
            Player: The active player (Player.X or Player.O).
        """
        return self._current_player
    
    def status(self) -> Status:
        """
        Get the current game status.
        
        Returns:
            Status: Current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """
        Get the winner of the game, if any.
        
        Returns:
            Player | None: The winning player or None if still in progress or draw.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.
        
        Returns:
            list[Move]: A shallow copy of the move history.
        """
        return self._history.copy()