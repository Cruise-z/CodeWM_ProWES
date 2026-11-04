"""Orchestration module for the Caro game logic."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main engine for managing Caro game state and transitions."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player who starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row coordinate where the move is made
            col: The column coordinate where the move is made

        Raises:
            GameOverError: If the game has already ended (won or drawn)
            InvalidMoveError: If the move is out of bounds or on an occupied cell
        """
        # Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate that the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move if all validations pass
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since the game has ended
        elif self._board.is_full():
            # The game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue the game by switching players
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, winner, and player status
        to the starting configuration.
        """
        # Reset the board to empty
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset the status
        self._status = Status.IN_PROGRESS
        # Reset the winner
        self._winner = None
        # Reset the current player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Return a snapshot of the current board state.

        Returns:
            A 2D list representing the board with Player instances or None
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O)
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW)
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the winning player if the game has ended in victory.

        Returns:
            The winner Player (Player.X or Player.O) if game is won,
            or None if game is still in progress or ended in a draw
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A list of Move records representing previous moves
        """
        return self._history.copy()