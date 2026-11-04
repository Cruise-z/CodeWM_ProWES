"""Game engine implementation for the Caro game.

This module contains the CaroGame class which orchestrates the complete game
logic including turn management, move validation, win detection, and state
transitions. The engine follows strict validation precedence and maintains
immutable game state through its public interface.
"""

# The module follows the domain decomposition where game orchestration imports
# from board, move, types, errors, and rules. This ensures clean dependency
# structure and prevents cyclic imports.

__all__ = ["CaroGame"]

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Engine class managing the complete lifecycle of a Caro game.

    This class encapsulates all game logic, state tracking, and rule enforcement.
    It validates moves in strict order: check game over first, then bounds,
    then occupancy. Upon successful moves it tracks state, detects wins/draws,
    and toggles turns accordingly.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size (int): The width and height of the square board, defaults to 15.
            first_player (Player): The player who makes the first move,
                                   defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        Validation follows strict precedence:
        1. If status != IN_PROGRESS: raises GameOverError before other checks.
        2. If board.in_bounds(row, col): raises InvalidMoveError for out of bounds.
        3. If board.is_empty(row, col): raises InvalidMoveError for occupied cell.

        On successful validation, places the player marker, records history,
        checks for a win, and transitions game state appropriately.

        Args:
            row (int): The target row coordinate.
            col (int): The target column coordinate.

        Raises:
            GameOverError: If attempt to make a move after game has ended.
            InvalidMoveError: If move is invalid according to current board rules
                              including out of bounds or cell already occupied.
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended.")

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are out of board bounds.")

        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place marker on an occupied cell.")

        # All validations pass - proceed with move execution
        self._board.set_cell(row, col, self._current_player)

        # Record this move for history
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected - update game state
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player

            # Do not change player because win is final state
            return

        # Not a winning move; check for a draw now
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not change player because it's final state
            return

        # Game continues - switch to other player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset game to initial state with fresh board, clear history,
        and first_player as starting player.

        This method completely re-initializes internal state allowing
        reuse of the CaroGame object for a fresh match.
        """
        # Reset board to empty state
        new_board = self._board.__class__(self._board._size)
        self._board = new_board
        
        # Reset game tracking
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board matrix for inspection.

        This is the safe external view of the board excluding direct references.
        Modifications made to this returned matrix won't affect internal game state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is due to make the next move."""
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the overall game."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game has concluded with a win, or None."""
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a copy of all recorded moves for replay or analysis."""
        return self._history.copy()