"""Engine for Caro game orchestration.

The CaroGame class implements game logic including turn management,
move validation, win detection, and state transition handling.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """Core game orchestration logic for Caro.

    Handles game lifecycle, turn management, validation, and win detection.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Board width/height; default 15
            first_player: Player to start; default Player.X
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Play a turn, updating state according to Caro game logic.

        Validation follows strict precedence:
        1. Check if the status is not IN_PROGRESS; raise if over
        2. Check bounds; raise if over
        3. Check for occupancy; raise if occupied

        On successful placement:
        - update internal state
        - add move to history
        - check for winning move
           - if won: set status and winner, don't toggle
           - else if full: set status to draw
           - else: proceed to next player
           - note: board is updated before check for performance

        Args:
             row: zero indexed, horizontal
             col: zero indexed, vertical

        Raises:
             GameOverError: if trying a turn after game ended
             InvalidMoveError: if coordinates are invalid or cell occupied
         """
        if self._status != Status.IN_PROGRESS:
             raise GameOverError()

        if not self._board.in_bounds(row, col):
           raise InvalidMoveError()

        if not self._board.is_empty(row, col):
           raise InvalidMoveError()

        # All validations pass: proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)
    
        if has_five_or_more(self._board, row, col, self._current_player):
           # Win detected
           self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
           self._winner = self._current_player
           # Do NOT advance current player
           return
           
        if self._board.is_full():
          # Full and no wins -> draw
           self._status = Status.DRAW
           return
           
        # Game proceeds to other player
        if self._current_player == Player.X:
           self._current_player = Player.O
        else:
           self._current_player = Player.X

    def reset(self) -> None:
        """Clear the board and reset all state variables.

        Restores initial conditions:
        - empty board
        - empty move history
        - IN_PROGRESS status
        - no declared winners
        - first_player as starting player
         """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Provide a deep copy snapshot of the current board.

        Allows external access to current state without risk of mutation.

        Returns:
             Current game grid as 2-D list
         """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Identify which player should play.

        Useful for UI prompts or AI thinking.

        Returns:
             Active Player (Player.X or Player.O)
         """
        return self._current_player

    def status(self) -> Status:
        """Indicates current state of the match.

        Useful for rendering game UI and understanding game progression.

        Returns:
             Game status (IN_PROGRESS, DRAW, etc.) as enum
         """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Indicates winner if match is completed.

        Useful for rendering game result and scoring.

        Returns:
             Winning Player if match ended in win, otherwise None
         """
        return self._winner
        
    def history(self) -> List[Move]:
        """Provide access to full chronological move record.

        Enables replay, analysis, and debugging of the match.

        Returns:
             Shallow copy (or safe read-only) version of move history
         """
        # Return a copy so callers can't inadvertently mutate internal state
        return self._history.copy()