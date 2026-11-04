"""Game engine for the Caro (Five-in-a-Row) game.

This module implements the CaroGame class which orchestrates game play,
including move validation, turn management, win detection, and state
transitions. The engine strictly enforces game rules and maintains
consistent game state.
"""

from typing import List, Optional, cast

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for managing the Caro game state and logic.

    This class encapsulates all aspects of the Caro game: board management,
    move validation, turn alternation, win detection, and state tracking.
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
        """Execute a move at the specified coordinates.

        This method validates the move according to Caro game rules:
        1. The game must still be in progress
        2. The coordinates must be within board boundaries
        3. The target cell must be empty

        If the move is valid, it places a stone, checks for a win,
        and transitions game state appropriately.

        Args:
            row: The target row coordinate.
            col: The target column coordinate.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out of bounds or
                occupied cell).
        """
        # Step 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations pass; proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Step 4: Check for a winning condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected, set appropriate status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not change player because winner is already determined
            return

        # Step 5: Check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 6: Toggle the current player for the next move
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, history, and restores initial game settings
        while maintaining the board size and first player preference.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A 2D list representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is due to make the next move.

        Returns:
            The Player (Player.X or Player.O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The Status enum representing the current state of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The Player who won, or None if the game is not won yet or is drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves made so far.
        """
        return self._history.copy()