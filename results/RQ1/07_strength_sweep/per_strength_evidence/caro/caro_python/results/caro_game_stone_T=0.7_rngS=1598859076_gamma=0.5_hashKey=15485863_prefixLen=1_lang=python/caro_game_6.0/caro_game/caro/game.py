"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro.

    Manages game state, validates moves, and enforces game rules.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: Which player starts the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Move is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner and set status
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do not toggle player since game is now over
        else:
            # Check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Toggle player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        All board positions are cleared, history is emptied,
        status is set back to IN_PROGRESS, and winner is cleared.
        The starting player is reset to the original first player.
        """
        # Reset the board
        self._board = Board(15)  # Reset to standard size

        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in victory.

        Returns:
            The player who won, or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list containing all moves made during the game.
        """
        return self._history.copy()