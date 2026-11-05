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
        
        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for a winner
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not update current player since the game is now over
        else:
            # If board is now full, it's a draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Game continues, switch player
                self._current_player = Player.X if self._current_player == Player.O else Player.O

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history,
        and restores initial settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board.

        Returns:
            A 2D list representing a snapshot of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """
        Return the player whose turn it currently is.

        Returns:
            The Player object for the current turn.
        """
        return self._current_player

    def status(self) -> 'Status':
        """
        Return the current game status.

        Returns:
            The Status enumeration indicating current game condition.
        """
        return self._status

    def winner(self) -> 'Player | None':
        """
        Return the player who won.

        This will be None if:
        - Game is still in progress
        - Game ended in a draw

        Returns:
            Player who won, or None if none or draw.
        """
        return self._winner

    def history(self) -> List['Move']:
        """
        Return a shallow copy of the move history.

        This allows external code to inspect past moves
        for analysis or display purposes.

        Returns:
            Shallow copy of the history list.
        """
        return self._history.copy()