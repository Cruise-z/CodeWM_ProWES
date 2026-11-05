"""CaroGame engine implementing the core game logic and state orchestration.

This module orchestrates the Caro game logic, handling player turns, 
validation precedence, win/draw detection, and state transitions. The 
engine enforces game rules and maintains internal state consistent with 
the domain model.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine coordinating Caro game operations and state management.

    This class implements the complete game logic, handling:
    - Validating moves and enforcing precedence rules
    - Managing player turns and game state
    - Detecting win conditions and draws
    - Tracking move history
    - Resetting game to initial state
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board dimensions and first player.

        Args:
            size: Board width/height in cells (default 15)
            first_player: Player starting the game (default Player.X)
        """
        self._board = Board(size)
        self._first_player = first_player
        self._current_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, validating and executing the specified move.

        Enforces game validation in strict order:
        1. If status != IN_PROGRESS: raise GameOverError before other checks
           (state preserved)
        2. If not board.in_bounds(row, col): raise InvalidMoveError
        3. If not board.is_empty(row, col): raise InvalidMoveError
        On successful validation:
        - Place stone at (row, col) for current player
        - Record move in history
        - Check win condition
           - Win: set status to winner's win status, set winner, don't toggle
           - Draw: set status to DRAW if board full
           - Normal: proceed to toggle current player
           - Otherwise: keep IN_PROGRESS and continue

        Args:
            row: Target board row coordinate
            col: Target board column coordinate

        Raises:
            GameOverError: If attempt to make move when game is not in progress
            InvalidMoveError: If move is invalid (out of bounds or cell occupied)
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass, now execute the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player (game ends)
        elif self._board.is_full():
            # Game ends in draw
            self._status = Status.DRAW
        else:
            # Game continues, alternate player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Clear the board, history, and reset all state variables to initial values.

        Restores the board to empty state, clears history, sets status back to
        IN_PROGRESS, winner back to None, and restores current player to first
        player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy view of the current board.

        Allows external components to query board content without modifying
        game internal state.

        Returns:
            Deep copy of the board matrix (list of list of Players or None)
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is due to make the next move.

        Returns:
            The active player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the game.

        Returns:
            Current game Status (IN_PROGRESS, X_WON, O_WON, DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game has ended in win.

        If the current status is not a win state, returns None.

        Returns:
            Winning Player (Player.X or Player.O) if the last move resulted in win,
            None if the current status is not a winning state
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve the complete move history.

        Provides external access to historical plays without risk of mutation.

        Returns:
            Shallow copy (or safe read-only version) of move history
        """
        return self._history.copy()