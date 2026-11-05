"""
Orchestrator for the Caro game.

This module contains the CaroGame class which coordinates the gameplay,
including move validation, win detection, game status management, and
turn handling.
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
    Represents the Caro game with board management, player turns, and game status.

    This class handles game orchestration including:
    - Managing board state and moves
    - Enforcing turn alternation
    - Detecting win conditions
    - Handling game resets
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
                  Defaults to 15 for a standard game board.
            first_player: The player to make the first move.
                          Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified coordinates.

        Follows strict validation precedence:
        1) If status != IN_PROGRESS: raise GameOverError before any other checks
           (history/state remains unchanged)
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError
        
        On success:
        - Updates the board with the player stone
        - Appends Move to history
        - Checks for a winning condition
          - On win: sets status to corresponding X_WON/O_WON,
            records the winner, and DOES NOT toggle current player
          - On non-win: if board.is_full(), mark as DRAW;
            otherwise, toggle current player and keep IN_PROGRESS

        Args:
            row: The zero-based row index of the move.
            col: The zero-based column index of the move.

        Raises:
            GameOverError: If move is attempted after game has finished.
            InvalidMoveError: If move is out of board bounds or on an
                              already occupied cell.
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game.")
    
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is outside the board bounds.")
    
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied.")
    
        # Perform the move on the board
        self._board.set_cell(row, col, self._current_player)
    
        # Create and record move
        move = Move(row, col, self._current_player)
        self._history.append(move)
    
        # Evaluate potential wins
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player after game win
            return
    
        # If no win, continue the match
        if self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
            self._winner = None
        else:
            # Continue playing with next player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This method clears the board, resets the history, winner,
        and current status back to initial settings (first player to go).
        
        After reset:
        - Board is cleared (all cells are None)
        - Game history is cleared
        - Game status is set to IN_PROGRESS
        - Current player is set to _first_player
        - Winner is set to None
        """
        self._board = Board(self._board.size)
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of the current board configuration.

        This provides read-only external access to board configuration.

        Returns:
            Current game board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.

        Returns:
            Current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Returns:
            Current game status (IN_PROGRESS, X_WON, O_WON, OR DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Return the player who won if any.

        If no winner exists yet, this returns None.

        Returns:
            Player who caused the win, or None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow list-like copy of move history.

        This allows external observation of the recorded game play.

        Note:
           The returned list should not be modified directly as it can
           affect internal game tracking.

        Returns:
            Shallow mutable list containing game Move records.
        """
        return self._history.copy()