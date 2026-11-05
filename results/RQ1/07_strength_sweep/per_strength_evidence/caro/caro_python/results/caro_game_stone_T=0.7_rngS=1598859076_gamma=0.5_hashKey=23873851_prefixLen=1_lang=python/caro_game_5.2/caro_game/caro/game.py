"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status
    from caro.errors import InvalidMoveError, GameOverError

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.errors import InvalidMoveError, GameOverError
from caro.rules import has_five_or_more


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, detects wins and draws,
    and maintains game state.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame with a given board size and first player.

        Args:
            size: The number of rows and columns in the square board.
            first_player: The player who starts the game.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move at the specified location.

        Validates the move against current game state and applies it if valid.
        Updates game state accordingly, including win/draw detection and
        player switching.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Step 1: Validate game status
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; proceed with move execution
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to next player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions.

        Restores the board to all None cells, clears the move history,
        resets the current player to the starting player, and
        sets the game status back to IN_PROGRESS.
        """
        self._board = Board(15)  # Re-initialize with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A deep copy of the current game board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player whose turn it currently is.

        Returns:
            The Player who is next to move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current game status.

        Returns:
            The current Status of the game (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the player who won the game, if applicable.

        Returns:
            The winning Player if the game has ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a list of all moves played in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()  # Return a copy to prevent external mutation