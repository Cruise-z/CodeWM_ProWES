"""
Orchestrator for the Caro Game state Machine.

This module contains the CaroGame class which handles game mechanics
including move validation, player turns, win detection, and game resets.
"""

from typing import final, List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


@final
class CaroGame:
    """
    Orchestrate gameplay for a Caro (Five in a Row) game.

    This class maintains the state of the board, tracks the current and
    starting players, manages the history of moves, and determines game status.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimension of the board (n x n). Defaults to 15.
            first_player: The player to make the first move. Defaults to Player.X.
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

        Enforce strict validation precedence:
        1. Check if game is still in_progress; raise GameOverError if not.
        2. Validate if move is within board bounds; raise InvalidMoveError if not.
        3. Validate if target cell is free; raise InvalidMoveError if not.
        4. Place the player stone on the board.
        5. Check for a winning configuration.
        6. Update game status and determine game end.

        Args:
             row: The zero-based row index of the target cell.
             col: The zero-based column index of the target cell.

        Raises:
             GameOverError: if move is attempted after game completion.
             InvalidMoveError: if move is_out_of_BOUNDS or on an OCCUPIED CELL.
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is already finished.")

        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds.")

        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied.")

        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Step 5: Winning check
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected, update state
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT change current player as the win is finalized
            return

        # Step 6: Draw or continue
        if self._board.is_full():
            self._status = Status.DRAW
        else:
            # Continue playing, switch player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the Game State to initial Condition.

        This method clears any existing game progress, resets the board to
        its initial blank state, clears history, and restores initial settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Player | None]]:
        """
         Obtain an independent view of the current Board Configuration.

        This provides a snapshot of the board's state without exposing
          the internal mutable grid. The returned matrix can safely
          by mutated by the caller withot  affecting the internal game board.

        Return:
             A new matrix reflecting the current game board status.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
         Get the Player Who Has the Turn.

        Return:
             Reference to Player (either PLAYER.X or Player.Y) currently allowed to play.
        """
        return self._current_player

    def status(self) -> Status:
        """
         Get the Overall Status of the Game.

        Return:
             A value from Status enumeration indicating current game stage.
        """
        return self._status

    def winner(self) -> Player | None:
        """
         Get the Winner of the Game, if Any.

        Return:
             None if draw or in_progress; otherwise the Player who caused the win.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
         Get a Copy of All the Moves Made In the Game.

        Return:
             A shallow listcopy of the internal move history.
        """
        return self._history[:]  # Shallow clone