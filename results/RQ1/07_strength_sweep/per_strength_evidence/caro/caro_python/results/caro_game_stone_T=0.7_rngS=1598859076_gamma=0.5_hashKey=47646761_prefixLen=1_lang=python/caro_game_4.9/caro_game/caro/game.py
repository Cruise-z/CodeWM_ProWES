"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the game mechanics,
including move validation, turn management, win detection, and game state changes.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Represents the Caro game engine.

    This class manages the game state, including the board, current player,
    game status, and move history. It enforces game rules and handles state
    transitions based on player actions.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new Caro game.

        Args:
            size: The size of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move by the current player.

        Args:
            row: The row index where the player wants to place a stone.
            col: The column index where the player wants to place a stone.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or
                              occupies a non-empty cell).
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board boundaries")
        
        # Step 3: Validate emptiness
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone on an occupied cell")
        
        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and update game status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle the player since the game is now over
            return
        
        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 7: Toggle player for next turn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, and restores
        the starting player and game status.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List["Player | None"]]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player object representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current status of the game.

        Returns:
            The Status enum value indicating the current game state.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the winner of the game, if any.

        Returns:
            The Player who won if the game has been won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow copy of the history list.
        """
        return self._history.copy()