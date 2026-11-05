"""Orchestration module for the Caro game.

This module implements the main game logic and state management
for the Caro game, coordinating moves, validation, win detection,
and game flow.
"""

from typing import List,Final
from .board import Board
from .move import Move
from .types import Player,Status
from .errors import InvalidMoveError,GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game class coordinating gameplay mechanics and state.

    This class handles game flow, move validation, win/draw checking,
    and maintains all game state.
    """
    
    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square game board. Default is 15.
            first_player: Which player starts the game. Default is Player.X.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Final[Player] = first_player
        self._first_player: Final[Player] = first_player
        self._status: Final[Status] = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: Final[List[Move]] = []

    def move(self, row: int, col: int) -> None:
        """Process a player move at the specified coordinates.

        Args:
            row: The row coordinate where the player wants to place a stone.
            col: The column coordinate where the player wants to place a stone.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the coordinates are out of bounds
                or if the cell is already occupied.
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate: Cell is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Validate: Cell is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed, execute the move
        # Set the cell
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
            # Set winner
            self._winner = self._current_player
        else:
            # Not a win, check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue game, toggle player
                self._current_player = Player.O if self._current_player == Player.X else Player.X
    
    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears all moves, resets the board to empty,
        and restores the initial game configuration.
        """
        # Reset the underlying board
        # We create a fresh Board instance rather than clearing the existing one
        # to ensure all the initial state properties hold
        self._board = Board(self._board.size)
        
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear the history
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """Return the current state of the game board.

        Returns:
            A snapshot of the internal game board state as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The player (Player.X or Player.O) whose turn is active.
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """ 
        return self._status
    
    def winner(self) -> Player | None:
        """Return the winning player, if any.

        Returns:
            The player (Player.X or Player.O) that won the game,
            or None if there is currently no winner (either no win or game in progress/draw).
        """ 
        return self._winner
    
    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A shallow copy of the list containing all moves made in the game.
        """ 
        return self._history.copy()