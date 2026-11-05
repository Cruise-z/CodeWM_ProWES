"""Game engine for the Caro (Five-in-a-row) game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine implementing the Caro game rules and state management."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (default is 15).
            first_player: The player to start the game (default is Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move according to the game's rules in strict precedence:
        1. Game is not over (status != IN_PROGRESS)
        2. Position is within board bounds
        3. Position is empty

        On success, updates the board state, records the move, and checks for win/draw conditions.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid due to bounds or occupation.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player, as the game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not toggle player, as the game is over
            return

        # Game continues - toggle player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to initial conditions."""
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board grid represented as a 2D list of Players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player who will make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current Game Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The Player who won, or None if the game is in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game so far.

        Returns:
            A list of Move objects in chronological order.
        """
        return self._history[:]