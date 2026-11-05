"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the gameplay,
managing game state, player turns, move validation, win detection, and
reset functionality according to the specified rules and contract.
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
    Represents a Caro game instance with full game orchestration logic.

    This class manages the board state, player turns, game status, and
    handles move validation, win detection, and game reset operations.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X):
        """
        Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board (defaults to 15)
            first_player: The player to make the first move (defaults to Player.X)
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified coordinates.

        This method implements the complete validation precedence for moves:
          1. Check if game has ended (GameOverError before any other checks)
          2. Check board bounds (InvalidMoveError for out of bounds)
          3. Check cell vacancy (InvalidMoveError for occupied cell)
          4. Apply the move if valid:
             - Set the cell on the board to current player
             - Append move to history
             - Check for a winning sequence
               * If won: update status to corresponding win, set winner, keep current player
               * If no win: check for a draw
                 + If drawn: update status to DRAW
                 + If no draw: toggle current player and keep IN_PROGRESS

        Args:
            row: The zero-based row index of the cell to occupy
            col: The zero-based column index of the cell to occupy

        Raises:
            GameOverError: If attempted to make a move when status is not IN_PROGRESS
            InvalidMoveError: If move violates board bounds or occupies a non-empty cell
        """
        # Validation 1: Game over?
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validation 2: Is the cell within board bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validation 3: Is the cell currently empty?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Apply the move since all validations passed
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a winning sequence
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update game status and set winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player since the game has already ended
        else:
            # Not won; check for a draw
            if self._board.is_full():
                # Board is full, game ended in a draw
                self._status = Status.DRAW
            else:
                # Game continues: switch player and keep IN_PROGRESS
                # Toggle between Player.X and Player.O
                # This assumes Player.X == "X" and Player.O == "O" and
                # the enum iteration works as expected (which is standard)
                # However safer implementation:
                next_player = Player.X if self._current_player == Player.O else Player.O
                self._current_player = next_player

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This reverts all board cells to empty (None), clears history, resets
        status to IN_PROGRESS, clears any winner, and restores first player as current.

        Note:
          - Current player is reset to match the initially selected first player.
        """
        # Reset the board to initial emptiness
        self._board = Board(self._board.size)
        # Clear move history and reset game status
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Restore first player as current player
        self._current_player = self._first_player

    def board(self) -> List[List['Player | None']]:
        """
        Return a snapshot of the current board's grid state.

        This provides a safe view of the board's current content without
        giving direct access to modify the internal grid. It returns a deep 
        copy of the board matrix.

        Returns:
            A new 2D list containing copies of the board's cell data,
            where each element is either a Player (X or O) or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """
        Return the player whose turn it currently is.

        Returns:
            Player.X if current turn belongs to X, Player.O for O's turn
        """
        return self._current_player

    def status(self) -> 'Status':
        """
        Return the current game status.

        Returns:
            Status.IN_PROGRESS while play is ongoing, Status.X_WON/Status.O_WON/Status.DRAW 
            if the respective condition was met during last move validation
        """
        return self._status

    def winner(self) -> 'Player | None':
        """
        Return the player who won the game if any.

        If Status is X_WON or O_WON, this returns the respective Winning Player.
        If Status is DRAW or still IN_PROGRESS, this returns None.

        Returns:
            Player who caused the win, None in case of draw or in progress games
        """
        return self._winner

    def history(self) -> List['Move']:
        """
        Return a shallow copy of the move history.

        Provides read-only access to recorded game events.

        Returns:
            Shallow copy of the internal move history as a List[Move];
            tests are allowed to inspect but should avoid modifying the returned object.
        """
        # Returning copy to prevent external modification from affecting internal invariant
        return self._history.copy()