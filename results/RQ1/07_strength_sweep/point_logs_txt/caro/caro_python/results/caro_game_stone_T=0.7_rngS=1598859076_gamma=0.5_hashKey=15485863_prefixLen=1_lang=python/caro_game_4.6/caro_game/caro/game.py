"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The Caro game engine that manages state transitions and validation.

    This class coordinates game logic including:
    - Validating moves according to the specified precedence
    - Updating the board and player states
    - Determining win/draw conditions
    - Maintaining move history
    - Resetting the game to initial state
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation follows strict precedence:
        1) If game is not IN_PROGRESS, raise GameOverError
        2) If move is out of bounds, raise InvalidMoveError
        3) If cell is occupied, raise InvalidMoveError
        4) On success, update board, history, and check win/draw conditions

        Args:
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied).
        """
        # Validate that we are allowed to make a move
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate that coordinates are within the board
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate that the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game is now over
        else:
            # Not a win, so check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue the game, toggle player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets history, winner, and status,
        and restores the first player as the current player.
        """
        # Reset the board to empty
        self._board = Board(self._board.size)
        # Clear game history
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset winner
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board.

        Returns:
            A 2D list representing the board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current state of the game.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if the game has ended in victory.

        Returns:
            The player who won the game, or None if there is no winner
            (either the game is still in progress or ended in a draw).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list of Move objects in the order they were played.
        """
        return self._history.copy()  # Return a copy to prevent mutation