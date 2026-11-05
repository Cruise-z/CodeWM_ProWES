"""Game engine implementation for the Caro game.

This module implements the CaroGame class which orchestrates game logic,
including move validation, turn management, win detection, and state
transitions. The engine follows strict validation precedence and
maintains an accurate history of moves.
"""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine class managing the Caro game state and logic.

    This class encapsulates all aspects of Caro game play including:
    - Tracking the current board state
    - Managing player turns
    - Validating moves according to game rules
    - Detecting win conditions
    - Tracking move history
    - Resetting game to initial state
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

        Args:
            row: The row coordinate to place the player's mark.
            col: The column coordinate to place the player's mark.

        Raises:
            GameOverError: If the game has already ended (win or draw).
            InvalidMoveError: If the move is invalid (out of bounds or cell occupied).
        """
        # Validation Order:
        # 1) Check if the game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a finished game.")

        # 2) Check if the move is within board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError(
                f"Cannot place player {self._current_player.name} at ({row}, {col}): "
                f"coordinates are out of bounds for a {self._board.size}x{self._board.size} board"
            )

        # 3) Check if the cell is already occupied
        if not self._board.is_empty(row, col):
            raise InvalidMoveError(
                f"Cannot place player {self._current_player.name} at ({row}, {col}): "
                "cell is already occupied"
            )

        # All validations passed - proceed with the move
        self._board.set_cell(row, col, self._current_player)

        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a winning condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Update the winner and status based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
            # Do NOT toggle _current_player as the win is final
        else:
            # Not won yet, check if board is full (Draw)
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
                # Do NOT toggle _current_player as the game is finished
            else:
                # Game continues, swap to other player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears board occupancy, history, and restores initial game settings.
        """
        # Create fresh board
        self._board = Board(self._board.size)
        # Reset player-turn tracking
        self._current_player = self._first_player
        # Reset game outcome tracking
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Reset move history
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Retrieve a deep copy of the current board state.

        This allows external consumers to inspect game state without
        risking accidental modification to internal state.

        Returns:
            A two dimensional list representing the current board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player who is to make the next move.

        Returns:
            The Player whose turn it currently is.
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

        If the current status is not a win state, this method returns None.

        Returns:
            The Player that has won the match, or None if the match is still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve a copy of the complete move history.

        This returns a list of all completed moves in chronological order.

        Returns:
            A list of all Moves made in this game so far.
        """
        # Return a copy (shallow) to maintain encapsulation
        return self._history.copy()