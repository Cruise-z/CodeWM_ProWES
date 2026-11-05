"""Orchestration engine for the Caro game.

This module implements the core game logic including:
- Turn handling
- Move validation with proper precedence
- Win/draw condition detection
- Game state management
- History tracking
"""

from typing import List, Optional,Final
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro (Gomoku) game.

    Manages all aspects of the game including:
    - Game board representation
    - Player turns and state management
    - Validations and rule enforcement
    - Win/draw condition detection
    - Game history tracking
    """
    
    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: Dimensions of the square game board (defaults to 15)
            first_player: Player who goes first (defaults to Player.X)
            
        Raises:
            ValueError: If the board size is less than 1
        """
        self._board: Final[Board] = Board(size)
        self._first_player: Final[Player] = first_player
        self._current_player: Player = first_player
        self._status: Final[Status] = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: Final[List[Move]] = []
        

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Implements precise validation order:
        1) First checks if game is still in progress
        2) Then validates board boundaries
        3) Finally validates cell emptiness
        
        Args:
            row: Row coordinate for the move
            col: Column coordinate for the move
            
        Raises:
            GameOverError: If game status is not IN_PROGRESS
            InvalidMoveError: If move is out of bounds or on occupied cell
        """
        # Validate: Game must still be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate: Cell position is within the board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Validate: Cell is currently unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed: execute the move
        # Set cell with the current player
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win conditions
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            # Set the winning player
            self._winner = self._current_player
        else:
            # Not a win: check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue game: switch to the next player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X


    def reset(self) -> None:
        """Reset the game to its initial state.
        
        Restores:
        - Empty board
        - Reset history
        - Game status back to IN_PROGRESS
        - Winner to None
        - Current player back to first player
        """ 
        # Reset the underlying board
        # We create a fresh Board instance rather than clearing the existing one
        # to ensure a clean, predictable state
        self._board = Board(self._board.size)
        
        # Clear the history
        self._history.clear()
        
        # Reset game status and winner
        self._status = Status.IN_PROGRESS
        self._winner = None
        
        # Reset current player
        self._current_player = self._first_player

        
    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.
        
        Returns:
            A 2-D list representing a copy of the board 
            with Player instances or None for occupied/empty cells
        """ 
        return self._board.to_matrix()

    
    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The current active player (Player.X or Player.O)
        """ 
        return self._current_player

    
    def status(self) -> Status:
        """Get the current status of the game.
        
        Returns:
            Current game status (IN_PROGRESS, X_WON, O_WON, or DRAW)
        """ 
        return self._status

    
    def winner(self) -> Optional[Player]:
        """Get the winning player if game has ended in victory.
        
        Returns:
            The victorious player (Player.X or Player.O) if game ends in X_WON or O_WON,
            None otherwise
        """ 
        return self._winner

    
    def history(self) -> List[Move]:
        """Get an immutable view of all moves made in the game.
        
        Returns:
            A shallow copy of the list containing all moves made
        """ 
        # Return a copy to prevent mutation from external code
        return self._history.copy()