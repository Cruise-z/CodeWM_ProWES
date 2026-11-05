"""Orchestration engine for the Caro game implementing core game logic."""

from typing import List,Final
from .board import Board
from .move import Move
from .types import Player,Status
from .errors import InvalidMoveError,GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine that manages state, validates moves, and controls gameplay.
    
    This class encapsulates the core game mechanics including:
    - Turn taking between players
    - Input validation
    - Win/draw condition checking
    - Game history tracking
    - Reset functionality
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The width and height of the square game board. Defaults to 15.
            first_player: Which player starts the game. Defaults to Player.X.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Final[Player] = first_player
        self._first_player: Final[Player] = first_player
        self._status: Final[Status] = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: Final[List[Move]] = []
    
    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.
        
        Args:
            row: The zero-based row coordinate.
            col: The zero-based column coordinate.
            
        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the coordinates are out of bounds or 
                              the cell is already occupied.
        """
        # Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Validate that cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # Make the actual move
        self._board.set_cell(row, col, self._current_player)
        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            # Set the winner
            self._winner = self._current_player
        elif self._board.is_full():
            # The game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue the game with the next player
            # Switch to the other player
            self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This clears all moves, resets the board to empty,
        restores the starting player, and marks the game as in progress.
        """
        # Reset the board
        self._board = Board(15)  # Create new board with default size
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear move history
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.
        
        Returns:
            A 2D list representing the state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.
        
        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the status of the ongoing game.
        
        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """Get the winning player if the game has ended in victory.
        
        Returns:
            The player who won, or None if the game is still in progress or ended in a draw.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Get the complete history of all moves made in the game.
        
        Returns:
            A list of Move records representing all moves played.
        """
        return self._history.copy()  # Return a copy to prevent mutation