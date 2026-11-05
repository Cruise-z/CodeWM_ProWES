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
    - Managing board state and turns
    - Validating moves
    - Detecting win conditions
    - Tracking game history
    - Handling resets
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to make the first move (defaults to Player.X).
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified position.

        Args:
            row: The zero-based row index of the move.
            col: The zero-based column index of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or on an
                              occupied cell).

        Note:
            After a successful move, if a player has formed a winning sequence,
            their player is set as the winner and game status changes to their victory.
            If board becomes full without winner, game status is set to DRAW.
            If neither of these happen, game proceeds to next player.
        """
        # Step 1: Game over validation (strictly before any other checks)
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")
        
        # Execute the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
        
        # Step 4: Winning condition check
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT switch player since the game is now over
            return
        
        # Step 5: Draw condition check
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Step 6: Switch players if still in_progress
        self._current_player = Player.X if self._current_player == Player.O else Player.O

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This method clears the board, resets the history,
        resets the status to IN_PROGRESS, and restores
        the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board state.

        Returns:
            A deep-copy of the board's internal grid representation.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """
        Return the player whose turn it currently is.

        Returns:
            Current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> 'Status':
        """
        Return the current game status.

        Returns:
            Current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> 'Player | None':
        """
        Return the player who won if the game has finished.

        Returns:
            Player who won (Player.X or Player.O) if X_WON or O_WON;
            None if IN_PROGRESS or DRAW.
        """
        return self._winner

    def history(self) -> List['Move']:
        """
        Return a shallow list containing game move history.

        Note:
            Returned list is safe to modify, doesn't expose internal mutable reference.

        Returns:
            Shallow copy of the history list of Move records.
        """
        return self._history[:]  # Shallow clone