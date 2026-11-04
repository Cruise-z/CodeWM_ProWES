"""Engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions. The class maintains internal state about the board, players,
and game progression according to the specified rules.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for Caro logic.

    This class manages the complete lifecycle of a Caro game, including:
    - Tracking board state
    - Managing player turns
    - Validating moves and applying rules
    - Detecting win conditions
    - Managing game resets
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with optional board size and first player.

        Args:
            size: Width and height of the square board (default is 15).
            first_player: Player to start the game (default is Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a move attempt at the specified coordinates.

        Applies validation in strict order:
        1. If game is not in progress → raise GameOverError
        2. If move is out of bounds → raise InvalidMoveError
        3. If cell is already occupied → raise InvalidMoveError

        On successful validation, places the current player's stone and
        checks for a win condition. Updates state appropriately:
        - Win: Sets status to X_WON/O_WON, winner, and stops player turnover
        - Draw: Sets status to DRAW if board becomes full
        - Normal play: Toggle next player in IN_PROGRESS state

        Args:
            row: Row index of the attempted move.
            col: Column index of the attempted move.

        Raises:
            GameOverError: If the game has already ended (won/drawn).
            InvalidMoveError: If the move is invalid (out of bounds or occupied).
        """
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move when game is not in progress.")

        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are out of bounds.")

        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone in an occupied cell.")

        # All validations passed, proceed with the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a winning move
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle _current_player since game is over
        elif self._board.is_full():
            # Game ends in a draw
            self._status = Status.DRAW
            # Do NOT toggle _current_player since game is over
        else:
            # Game continues
            # Next player's turn
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, and restores initial game settings.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a deep copy of the current board state.

        Returns:
            A two-dimensional list representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The Player (X or O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The Status enum representing the current game outcome/state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended in a win.

        Returns:
            The winning Player (X or O) or None if the game is in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A list of all Moves made in this game so far.
        """
        return self._history.copy()