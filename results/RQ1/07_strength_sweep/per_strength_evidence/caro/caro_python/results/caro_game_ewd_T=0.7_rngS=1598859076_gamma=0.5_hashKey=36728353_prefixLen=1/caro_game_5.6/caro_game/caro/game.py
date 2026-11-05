"""Engine implementation for the Caro game logic.

This module contains the CaroGame class which orchestrates the gameplay
by handling player turns, validating moves, detecting wins/draws, and
maintaining game state.
"""

from typing import List, Optional, final

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


@final
class CaroGame:
    """Core game engine managing the Caro game lifecycle and state."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game with specified board size and first player.

        Args:
            size: Width and height of the square board (default is 15).
            first_player: Player to start the game (default is X).
        """
        self._board: final[Board] = Board(size)
        self._current_player: final[Player] = first_player
        self._first_player: final[Player] = first_player
        self._status: final[Status] = Status.IN_PROGRESS
        self._winner: final[Optional[Player]] = None
        self._history: final[List[Move]] = []

    def move(self, row: int, col: int) -> None:
        """Play a stone at the specified coordinates.

        This method implements strict validation precedence:
        1. First validates that the game is not over
        2. Then validates bounds
        3. Then validates cell is empty
        4. Then places the stone and processes the outcome

        Args:
            row: Row index (0-based) to place the stone.
            col: Column index (0-based) to place the stone.

        Raises:
            GameOverError: If the game has already ended (won/draw).
            InvalidMoveError: If the move is invalid:
                             - outside board limits
                             - cell already occupied
        """
        # Validate 1: Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move after the game has ended")

        # Validate 2: Check if the position is in bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(f"Position ({row}, {col}) is out of bounds for a {self._board.size}x{self._board.size} board")

        # Validate 3: Check if the position is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(f"Cell ({row}, {col}) is already occupied")

        # All validations passed, now execute the move
        self._board.set_cell(row, col, self._current_player)

        # Record this move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a winning condition with the newly placed stone
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player

            # Do not change player because winner has already been determined and assigned.
            # Game ends immediately upon reaching 5 or more stones.

            # Return here to avoid further processing after a win
            return

        # Not won yet, check for a draw (full board)
        if self._board.is_full():
            self._status = Status.DRAW
            # Winner remains None for a draw case
            # Do not change player because it's already in DRAW status
            return

        # Game continues, swap to other player
        if self._current_player == Player.X:
            self._current_player = Player.O
        else:
            self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state."""
        # Reset board to empty state
        self._board = Board(self._board.size)

        # Reset game tracking properties
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a copy of the current board state.

        Returns:
            A two-dimensional list representing the board grid
            where None indicates empty cells, and Player values
            indicate occupied positions.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve the player who is to make the next move.

        Returns:
            The Player (X or O) whose turn it currently is.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve the current status of the game.

        Returns:
            One of the Status enum values (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve the winner if the game has ended in win, or None if in progress or draw.

        Returns:
            The victorious Player (either X or O) or None if the
            game hasn't ended in win or has ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a copy of the list of all completed moves.

        Returns:
            A shallow copy list of all recorded Moves in chronological order.
        """
        return self._history.copy()