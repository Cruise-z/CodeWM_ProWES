"""
Orchestrator for the Caro game.

This module contains the CaroGame class which coordinates the
gameplay logic, manages the board state, tracks player turns,
and enforces game rules and validations.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """
    Represents a Caro (Five in a Row) game.

    This class handles game orchestration including:
      - Managing board state
      - Tracking player turns
      - Enforcing game rules and validations
      - Determining game outcomes (win/draw)
      - Recording game history
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a CaroGame instance.

        Args:
            size: The dimension of the square game board (defaults to 15).
            first_player: The player to begin the game (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player move at the specified position.

        This method performs validation in the following precedence:
          1. Check if game is still in progress; if not, raise GameOverError
          2. Check if position is within board bounds; if not, raise InvalidMoveError
          3. Check if position is occupied; if so, raise InvalidMoveError
          4. Place the player stone on the board
          5. Check for a winning condition
          6. Update game status (WIN/DRAW) or switch player turn

        Args:
            row: The zero-based row index to place the stone.
            col: The zero-based column index to place the stone.

        Raises:
            GameOverError: If called when the game has already ended.
            InvalidMoveError: If row/col are outside the board or if position is occupied.
        """
        # Step 1: Game over validation
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Game is already finished")

        # Step 2: Boundary check
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")

        # Step 3: Occupancy check
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Position is already occupied")

        # Step 4: Make move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Step 5: Winning condition check
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player as the win is finalized
        else:
            # Step 6: Draw condition check or player swap
            if self._board.is_full():
                # Board is full, game ended in a draw
                self._status = Status.DRAW
            else:
                # Continue playing, switch player
                # Use xor equivalent to swap players
                # This assumes Player.X and Player.O are the only two
                # and we are using the enum identity comparison
                # We toggle between them directly
                next_player = Player.X if self._current_player == Player.O else Player.O
                self._current_player = next_player

    def reset(self) -> None:
        """
        Reset the game to initial state.

        This restores all board cells to unoccupied, clears history,
        resets the status to IN_PROGRESS, winner to None, and
        switches the starting player to _first_player.
        """
        # Reset the board to initial empty state
        self._board = Board(self._board.size)
        # Clear history
        self._history = []
        # Reset state
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Restore first player as current player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """
        Return a snapshot of the current game board.

        This provides a safe representation for external inspection
        and can't be modified directly through the returned data.

        Returns:
            Current game board as a list-of-list of Player or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.

        Returns:
            Player.X if X's turn, Player.O if O's turn.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.

        Returns:
            Current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """
        Return the player who won if the game ended in a win.

        This will be None if:
          - Game is still in progress
          - Game ended in a draw

        Returns:
            Player who caused the win or None if not applicable.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return a shallow copy of the current move history.

        This allows external code to review previously made moves
        without the ability to modify the internal list.

        Returns:
            Shallow-copy of the current move history.
        """
        return self._history[:]  # Shallow copy