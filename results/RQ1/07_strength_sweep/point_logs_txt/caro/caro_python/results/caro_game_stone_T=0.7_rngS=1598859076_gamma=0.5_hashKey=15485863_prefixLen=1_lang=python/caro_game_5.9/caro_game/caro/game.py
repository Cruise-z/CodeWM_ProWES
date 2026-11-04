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
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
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

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winning player
            winner = self._current_player
            # Set game status and winner
            if winner == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = winner
            # Do not toggle player since the game is now over
        else:
            # Check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do not toggle player since the game is now over
            else:
                # Continue the game by toggling player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the initial player.
        """
        # Reset the board to empty
        # We recreate it to ensure a clean state
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset the status
        self._status = Status.IN_PROGRESS
        # Reset the winner
        self._winner = None
        # Reset the first player as the starting player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the current state of the board.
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
            The current status of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in a win.

        Returns:
            The player who won, or None if there is no winner (draw or in progress).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list containing all moves made in the order they were played.
        """
        return self._history.copy()