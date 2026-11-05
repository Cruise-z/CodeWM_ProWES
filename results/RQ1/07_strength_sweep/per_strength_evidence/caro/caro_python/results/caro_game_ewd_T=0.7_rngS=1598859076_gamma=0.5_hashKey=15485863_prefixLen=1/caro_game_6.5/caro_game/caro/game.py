"""Orchestration module for the Caro game logic."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main engine for managing Caro game state and transitions."""
    
    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Defaults to 15.
            first_player: Which player starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The zero-based row coordinate.
            col: The zero-based column coordinate.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the position is out of bounds or occupied.
        """
        # Validate that move is allowed before proceeding
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate bounds and emptiness
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply the move if all validations pass
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win conditions
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            
            # Set winner and do NOT toggle player
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full, game ends in Draw
            self._status = Status.DRAW
        else:
            # Continue game with next player
            # Toggle the active player
            self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """Reset the game to the initial state.
        
        This clears all moves, resets the board, and prepares the game 
        to start fresh with the first player.
        """
        # Reset the underlying board 
        self._board = Board(self._board.size)
        
        # Reset game status
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []
        
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Return the current state of the board."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it is."""
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.""" 
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Return the winning player if game has ended with a win, else None."""
        return self._winner
    
    def history(self) -> List[Move]:
        """Return the history of all moves made in the game so far.""" 
        return self._history.copy()