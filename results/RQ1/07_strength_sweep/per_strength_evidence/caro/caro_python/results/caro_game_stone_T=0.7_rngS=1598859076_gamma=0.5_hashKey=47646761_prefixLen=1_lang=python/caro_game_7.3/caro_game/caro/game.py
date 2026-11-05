"""
CaroGame engine implementing game orchestration and rule enforcement.

This module contains the CaroGame class which coordinates the gameplay,
managing board updates, player turns, win detection, and game state.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    from .board import Board
    from .move import Move
    from .types import Player, Status
    from .errors import InvalidMoveError, GameOverError


from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """
    Represents the Caro (Five in a Row) game.

    This class handles game orchestration including:
    - Managing board state and turns
    - Enforcing game rules and move validation
    - Detecting win conditions and draws
    - Tracking game history
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board (defaults to 15).
            first_player: The player to make the first move (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified coordinates.

        Args:
            row: The zero-based row index of the move.
            col: The zero-based column index of the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or on an
                              occupied cell).

        Note:
            After a successful move, if player has Won, game status is updated
            and current player is not toggled. Otherwise, player is switched
            unless board is Full (which leads to draw).
        """
        # 1) Validate Game State
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is over, cannot make more moves.")

        # 2) Validate Move Coordinates
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Coordinates out of board bounds.")
    
        # 3) Validate Move Availability
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position already occupied.")

        # Perform the Move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Evaluate Win / Draw Conditions
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT switch player as the win is finalized
        elif self._board.is_full():
            # Board is Full
            self._status = Status.DRAW
            self._winner = None
        else:
            # Continue Game
            self._toggle_current_player()
    
    def reset(self) -> None:
        """
        Reset the game to initial state.

        This method clears the board, resets the history,
        restores initial status, and reverts control to 
        the starting player.
        """
        self._board = Board(self._board.size)
        self._history = []
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """
        Return a snapshot of the current game board.

        Returns:
            A deep-copy of the board's grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.

        Returns:
            The Player (either X or O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current status of the game.

        Returns:
            Current game Status (in Progress, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Return the player who won if the game ended in a win.

        Returns:
            Player who caused the win (either X or O) or None if
            game ended in a draw or is still in progress.
        """
        return self._winner 

    def history(self) -> List[Move]:
        """
        Return a snapshot of the history of the current game.

        Note:
           This provides a shallow view of the history list; tests
           should not attempt modification. The returned list should
           not be modified directly by external code.

        Returns:
           List of Move records representing all completed moves.
        """
        return self._history

    def _toggle_current_player(self) -> None:
        """
        Internal helper method to alternate between Player.X and Player.O.
        """
        self._current_player = Player.O if self._current_player == Player.X else Player.X