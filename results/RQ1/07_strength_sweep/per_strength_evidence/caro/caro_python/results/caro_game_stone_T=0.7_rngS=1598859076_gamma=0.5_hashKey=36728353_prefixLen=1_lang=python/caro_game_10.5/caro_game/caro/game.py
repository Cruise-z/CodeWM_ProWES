"""Engine implementation for Caro game orchestration.

The CaroGame class manages the complete game lifecycle,
including move validation, turn management, win detection,
and game resetting.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game orchestration logic for Caro.

    Handles game setup, turn management, validation,
    win detection, and state transition.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width and height; must be positive.
            first_player: Player to start the match.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    
    def move(self, row: int, col: int) -> None:
        """Perform a turn, updating state and detecting game outcome.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raise GameOverError.
        2. If not board.in_bounds(): raise InvalidMoveError.
        3. If not board.is_empty(): raise InvalidMoveError.
        On successful validation:
        - Place marker at (row, col).
        - Record_move to history.
        - Check for five or more in-a-row.
        - Win: set status and winner; do not change player.
        - Draw: set status to DRAW if board full.
        - Otherwise: switch player and continue.

        Args:
             row: Vertical position to place marker.
             col: Horizontal Position topplace_marker.

        Raises:
             GameOverError: If move is attempted after game over.
             InvalidMoveError: If move violates location or occupation rules.
        """
        if self._status != Status.IN_PROGRESS:
             raise GameOverError()

        
        if not self._board.in_bounds(row, col):
             raise InvalidMoveError()

        
        if not self._board.is_empty(row, col):
             raise InvalidMoveError()

        
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

       
        if has_five_or_more(self._board, row, col, self._current_player):
            
            if self._current_player == Player.X:
                  self._status = Status.X_WON
             else:
                  self._status = Status.O_WON
             self._winner = self._current_player
           
        elif self._board.is_full():
              self._status = Status.DRAW
           
        else:
              self._current_player = Player.O if self._current_player == Player.X else Player.X


    def reset(self) -> None:
        """Resign the board to its initial empty state.

        Clear history, restore winner=None, status to
         IN_PROGRESS, and reset the current player
         to match the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    
    def board(self) -> List[List[Optional[Player]]]:
        """Snapshot current board grid.

        Provides external access to current state without allowing
         mutation.

        Returns:
             Deep copy (shallow list, deep contents) as two dimensional list.
        """
        return self._board.to_matrix()

    
    def current_player(self) -> Player:
        """Identify player who should play on next move.

        Returns:
             Player whose mark goes next.
        """
        return self._current_player

    
    def status(self) -> Status:
        """Retrieve current state of the match.

        Useful for determining if the match is ongoing,
          concluded with a winner, or drawn.

        Returns:
             Game status enumeration.
        """
        return self._status


    def winner(self) -> Optional[Player]:
        """Identify victor if match has concluded in win.

        Should be called only when game.status() is X_WON or O_WON.

        Result is None if the match is in progress or drawn.

        Returns:
             Winning Player or None.
        """
        return self._winner


    def history(self) -> List[Move]:
        """Access full log od all completed moves.

        Provides historical data useful for replay, analysis,
          or state reconstruction.

        Result is either a copy or read-only interface.

        Returns:
             List of immutable Move recording.
        """
        return self._history[:]