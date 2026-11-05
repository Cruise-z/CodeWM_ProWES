"""CaroGame engine implementing move validation, turn management, and win detection."""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine orchestrating the Caro game logic.

    Handles turn management, validation, win detection, and state transition.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: Width and height of the square board; must be >= 1.
            first_player: Player to start the match.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Perform a game move.

        Validation follows strict precedence:
        1. Check if the game is already over
        2. Validate board limits
        3. Validate the targeted square is not taken.

        Args:
             row: zero-based vertical offset
             col: zero-based horizontal offset

        Raises:
             GameOverError: If the status is not in_progress
             InvalidMoveError: If the position is invalid (out of
                 bound or already occupied)
         """
        if self._status != Status.IN_PROGRESS:
             raise GameOverError()

         # Validate board limits
         if not self._board.in_bounds(row, col):
             raise InvalidMoveError()

         # Validate the square is not taken
         if not self._board.is_empty(row, col):
             raise InvalidMoveError()

         # All checks have been passed; place the player marker
         # and update game logic
         # Place marker on board
         self._board.set_cell(row, col, self._current_player)

         # Record this valid move
         new_move = Move(row, col, self._current_player)
         self._history.append(new_move)

         # See if the last move resulted in win condition
         if has_five_or_more(self._board, row, col, self._current_player):
             # Update the status and winner
             self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
             self._winner = self._current_player
             # Do not switch player because winner is already determined
             return

         # Not won yet, check if board is full
         if self._board.is_full():
              self._status = Status.DRAW
         else:
              # Still in progress, swap current player
             if self._current_player == Player.X:
                  self._current_player = Player.O
             else:
                  self._current_player = Player.X

    def reset(self) -> None:
        """Resets the board to its initial state.

        Cleans the board, erases previous play moves, and restores
         original starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Returns a matrix view of the current board.

        Provides external access to current board content without allowing
         modifications to internal state.

        Returns:
             Deep copy (snapshot) representation as a list of list of players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Returns the player who is to make the next move.

        This can be used to determine whose action is expected.

        Returns:
             Player identifier (either X or O)
         """
        return self._current_player

    def status(self) -> Status:
        """Returns the current status of the match.

        This indicates if the match is ongoing or has concluded.

        Returns:
             One value from Status enum
         """
        return self._status
    
    def winner(self) -> Optional[Player]:
        """Returns the winner if the match has concluded with a victor.

        If the match is in progress or ended in stale mate, returns None.

        Returns:
             Winning Player (Player_X or Player_O) or None
         """
        return self._winner
        
    def history(self) -> List[Move]:
        """Returns the list of all recorded valid moves.

        Provides historical access to played turns.

        Returns:
             Shallow copy (view) listing the sequence of moves (as records),
              ordered chronologically.
         """
        return self._history.copy()