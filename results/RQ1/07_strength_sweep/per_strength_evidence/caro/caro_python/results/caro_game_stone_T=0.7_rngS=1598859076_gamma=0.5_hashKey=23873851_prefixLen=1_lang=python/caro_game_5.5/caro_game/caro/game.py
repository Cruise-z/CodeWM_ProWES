"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state, moves, and win conditions.

    The game follows these rules:
    - Two players, X and O, take turns placing their stones on a 15x15 grid.
    - Players alternate turns starting with X.
    - A player wins by forming five or more stones in a row horizontally,
      vertically, or diagonally.
    - The game ends in a draw if the board fills without a winner.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a board and initial state.

        Args:
            size: The number of rows and columns in the square board.
                Must be >= 1.
            first_player: The player who starts the game.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Attempt to place the current player's mark at the specified location.

        Validates the move against all game rules and updates the game state
        accordingly. The order of checks is strictly:
        1. Check if game is already over (GameOverError)
        2. Check if move is within board boundaries (InvalidMoveError)
        3. Check if cell is unoccupied (InvalidMoveError)
        4. If validation passes, place the mark and update the game state

        If a player achieves a line of 5 or more stones, they are declared the
        winner and the game state becomes WIN. If the board fills completely
        without a winner, it declares a DRAW.

        Raises:
            GameOverError: When the current status is not IN_PROGRESS.
            InvalidMoveError: When the move is out-of-bounds or on an occupied cell.
        """
        # 1. Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2. Check if move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3. Check if cell is unoccupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks have passed, proceed with move
        # 4. Place player's mark on board
        self._board.set_cell(row, col, self._current_player)

        # Record this move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player (since game is over)
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do NOT toggle player (since game is over)
            else:
                # Continue playing, toggle to next player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to its initial conditions."""
        # Re-initialize board to new empty state
        self._board = Board(self._board.size)
        # Restore initial player order
        self._current_player = self._first_player
        # Reset game state
        self._status = Status.IN_PROGRESS
        # Clear winner
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Obtain a snapshot of the current game board.

        Returns:
            A new list of lists representing the current state of the grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            Player.X if it's X's turn, Player.O if it's O's turn.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            Status.IN_PROGRESS if game is active.
            Status.X_WON if player X has won.
            Status.O_WON if player O has won.
            Status.DRAW if the game concluded in a draw.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won the game, if applicable.

        Returns:
            Player.X if player X won.
            Player.O if player O won.
            None if the game is still in progress or resulted in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Obtain a list of all valid moves played so far.

        Returns:
            A shallow copy of the move history list.
        """
        # Return a copy to prevent external modification
        return self._history.copy()