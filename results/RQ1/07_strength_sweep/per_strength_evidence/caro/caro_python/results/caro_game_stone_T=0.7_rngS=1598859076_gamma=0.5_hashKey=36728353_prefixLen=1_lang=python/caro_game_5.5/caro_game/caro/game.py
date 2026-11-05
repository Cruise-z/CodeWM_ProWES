"""Engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine managing board state, turn order, and game logic.

    This class encapsulates all aspects of the Caro game logic, including
    move validation, turn management, win detection, and state tracking.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Default is 15.
            first_player: Which player starts the game. Default is Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player.

        This method validates the move according to Caro game rules:
        1) Game must not be over
        2) Coordinates must be in bounds
        3) Target cell must be empty

        If valid, places the player's stone and checks for a win or draw.

        Args:
            row: The target row coordinate.
            col: The target column coordinate.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        # 1) Check if game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")

        # 2) Check bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move position is out of bounds")

        # 3) Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place stone on an occupied cell")

        # All validations passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player since game is over
            return

        # Not a win; check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Game continues; switch player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and resets game state variables
        while maintaining the board size and first player settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a copy of the current board state.

        Returns:
            A 2D list representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The Status enum value representing the current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in victory.

        Returns:
            The Player who won, or None if the game is in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list of all Moves made during the current game.
        """
        return self._history[:]