"""Orchestration engine for the Caro game.

This module implements the core game logic including:
- Turn handling and validation precedence
- Board update management
- Win/draw condition detection
- Game history tracking
- Reset functionality
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro (Gomoku) game implementation.

    This class coordinates game flow, validates moves, tracks game state,
    and manages win/draw conditions according to the standard Gomoku rules.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: Positive integer indicating the dimension of the square board.
                  Defaults to 15.
            first_player: Player who goes first. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Validation order is strictly enforced:
        1) If game is not in progress, raise GameOverError
        2) If coordinates out of bounds, raise InvalidMoveError
        3) If cell occupied, raise InvalidMoveError
        4) Otherwise, execute move and check win/draw condition

        Args:
            row: Row index for the move.
            col: Column index for the move.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Cell is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set win status and winner
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full, game is a draw
            self._status = Status.DRAW
        else:
            # Continue game, toggle player
            # Switch to the other player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Resets:
        - Board to empty
        - History to empty
        - Game status to IN_PROGRESS
        - Winner to None
        - Current player to first player
        """
        # Recreate the empty board
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset winner
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing a copy of the internal game board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player if game has ended in victory.

        Returns:
            The winner (Player.X or Player.O) if game ended in victory,
            None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the complete history of all moves made in the game.

        Returns:
            A list containing all moves made in the order they were played.
        """
        return self._history.copy()  # Return a copy to prevent mutation