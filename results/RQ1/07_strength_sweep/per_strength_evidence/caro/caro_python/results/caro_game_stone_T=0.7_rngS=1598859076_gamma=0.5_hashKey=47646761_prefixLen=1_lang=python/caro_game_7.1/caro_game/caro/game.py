"""
Orchestrator for the Caro game.

This module contains the CaroGame class which coordinates the
game logic, including turn management, validation, win detection,
and game state transitions.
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
    Represents a Caro (Five in a Row) game instance.

    This class handles game orchestration including:
    - Managing board state
    - Tracking current player and game status
    - Executing moves with proper validation
    - Detecting win conditions
    - Handling resets
    """

    def __init__(self, size: int = 15, first_player: 'Player' = Player.X) -> None:
        """
        Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to start the game (defaults to Player.X).
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move at the specified position.

        Args:
            row: The zero-based row index.
            col: The zero-based column index.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or
                              cell occupied).
        """
        # Validate the current game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Validate the requested coordinates are on the board
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Validate the requested coordinates are empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Perform the requested move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Check for a winning condition
        if has_five_or_more(
            self._board,
            row,
            col,
            self._current_player
        ):
            # A player has won
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player since the game has ended
        elif self._board.is_full():
            # Board is filled with no winner - a draw
            self._status = Status.DRAW
        else:
            # Continue playing; switch player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This method clears the board, resets the history,
        and reverts the state to match the starting configuration.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board state.

        This method provides a safe view of the board's contents
        to external code that wants to inspect but not modify the state.

        Returns:
            A 2D list containing copies of the board's contents.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """
        Return the player whose turn it currently is.

        Returns:
            The Player object for the current active player.
        """
        return self._current_player

    def status(self) -> 'Status':
        """
        Return the current status of the game.

        Returns:
            The Status enumeration indicating the current game status.
        """
        return self._status

    def winner(self) -> 'Player | None':
        """
        Return the player who won if the game has finished.

        If the status is not X_WON or O_WON, this returns None.

        Returns:
            Player object if player has one, None otherwise.
        """
        return self._winner

    def history(self) -> List['Move']:
        """
        Return the history of moves that were successfully played.

        This method provides a safe access to past moves without allowing
        modification from outside the class.

        Returns:
            Shallow copy of the history list.
        """
        return self._history.copy()