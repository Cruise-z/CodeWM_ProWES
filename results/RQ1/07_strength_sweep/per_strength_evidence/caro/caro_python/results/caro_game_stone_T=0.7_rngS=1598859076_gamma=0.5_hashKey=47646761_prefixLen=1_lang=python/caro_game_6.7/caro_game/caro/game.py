"""
Orchestrator for the Caro (Gomoku) game.

This module contains the CaroGame class which manages the game state,
processes moves, enforces game rules, and handles game transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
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
    Represents a Caro (Gomoku) game instance.

    This class handles game initialization, player turns, move validation,
    win detection, draw conditions, and game reset functionality.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimension of the square board (default: 15).
            first_player: The player to make the first move (default: Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Process a player's move at the specified coordinates.

        Args:
            row: The zero-based row index of the target cell.
            col: The zero-based column index of the target cell.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or
                              cell occupied) while the game is in progress.
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Step 3: Validate if cell is occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 5: Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and update status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game is now over
            return
        
        # Step 6: Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 7: Switch players if still in progress
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, and restores
        initial gameplay parameters such as the starting player and status.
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
            A deep copy of the board's grid representation.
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
        Get the player who won the game, if any.

        Returns:
            The winning Player if the status is X_WON or O_WON;
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow list containing all Move records of the current game.
        """
        return self._history.copy()