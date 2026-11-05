"""
Orchestration engine for the Caro game.

This module contains the CaroGame class which coordinates the game mechanics,
including move validation, turn management, win detection, and game state transitions.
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
            size: The dimension of the square board. Must be >= 1.
            first_player: The player to start the game. Defaults to Player.X.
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
            row: The row index where the player wants to place their stone.
            col: The column index where the player wants to place their stone.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied cell).
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move is outside the board boundaries")
        
        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone on an occupied cell")
        
        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle the player since the game is now over
        else:
            # If board is full, it's a draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Game continues, switch player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, and restores
        the starting conditions for a new game.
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
            A deep copy of the board's grid as a 2D list.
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
            The Status enumeration indicating the current game state.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the winner of the game, if any.

        Returns:
            The Player who won the game, or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of all moves made in the current game.

        Returns:
            A shallow copy of the list containing all Move records.
        """
        return self._history.copy()