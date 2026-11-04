"""Orchestration engine for the Caro game."""

from typing import List, Optional

from caro.board import Board
from caro.move import Move
from caro.rules import has_five_or_more
from caro.types import Player, Status
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Engine that orchestrates Caro game state transitions and validations."""
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The size of the square board (default is 15).
            first_player: The player who starts the game (default is Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.
        
        Validates the move according to the game rules and updates state.
        Raises exceptions if the move is invalid or the game is over.
        
        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.
            
        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out-of-bounds or occupies an occupied cell.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
            
        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
            
        # Validate empty cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
            
        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player after win
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Toggle player for next turn
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.
        
        Returns:
            A deep copy of the board's internal grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it is.
        
        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.
        
        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if any.
        
        Returns:
            The winning player if the game has been won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the move history.
        
        Returns:
            A shallow copy of the move history.
        """
        return self._history.copy()