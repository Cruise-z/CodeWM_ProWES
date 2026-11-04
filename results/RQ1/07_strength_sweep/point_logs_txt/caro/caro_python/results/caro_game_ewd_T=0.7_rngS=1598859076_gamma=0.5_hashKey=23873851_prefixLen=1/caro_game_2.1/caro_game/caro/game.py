"""Orchestration engine for the Caro game.

This module implements the CaroGame class which serves as the central
engine for managing game state, validating moves, and handling game
logic transitions including wins, draws, and resets.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game engine for Caro (Gomoku) gameplay.

    This class manages the complete game state and logic, including
    move validation, turn management, win/draw detection, and game
    reset functionality.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size: The dimension of the square board (default is 15)
            first_player: The player to start the game (default is Player.X)

        Raises:
            ValueError: If size is less than 1
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        This method validates the move according to Caro rules and
        updates the game state accordingly. The validation order is strict:
        1. Check if game is already over (GameOverError)
        2. Check if coordinates are in bounds (InvalidMoveError)
        3. Check if cell is empty (InvalidMoveError)
        4. If valid, place the stone and update game state

        Args:
            row: The row index where the move is made
            col: The column index where the move is made

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move violates game rules
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if coordinates are in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, proceed with move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player - game ends here
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the game state, history, and
        returns to the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the current board as a 2D list
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has been won.

        Returns:
            The winning player if the game is in a win state,
            None otherwise
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the complete move history.

        Returns:
            A shallow copy of the move history list
        """
        # Return a shallow copy to prevent external mutation
        return self._history.copy()