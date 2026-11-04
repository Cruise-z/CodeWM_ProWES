"""Orchestration engine for the Caro game."""

from typing import List, TYPE_CHECKING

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
    """Engine orchestrating the Caro game mechanics.

    This class handles game state management, move validation, win detection,
    and turn management according to Caro rules.
    """

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square board. Must be >= 1.
            first_player: The player to start the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row index where the move is to be made.
            col: The column index where the move is to be made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or
                              occupies a non-empty cell).

        Note:
            After a successful move, if a player wins, their player is not
            toggled; otherwise, it is toggled to the next player.
        """
        # Step 1: Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate emptiness
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set the winner and update status
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle the player since the game is now over
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 7: Toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board, resets the history, and restores
        the starting conditions for a new game.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board's grid as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player object representing the current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The Status enumeration indicating the current game state.
        """
        return self._status

    def winner(self) -> Player | None:
        """Get the winner of the game, if any.

        Returns:
            The Player who won the game, or None if the game is still in
            progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a snapshot of the game move history.

        Returns:
            A shallow copy of the list containing all Moves played so far.
        """
        return self._history.copy()