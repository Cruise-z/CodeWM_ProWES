"""
Engine implementation for the Caro game.

This module implements the CaroGame class, which orchestrates the game state
transitions, move validation, and win/draw detection according to the rules
of the Caro game.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, and determines when
    the game ends with a win or draw.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the given board size and first player.

        Args:
            size: The size of the square board. Default is 15.
            first_player: The player who goes first. Default is Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        The move is validated according to the rules of Caro:
        1. The game must not be over (Status.IN_PROGRESS)
        2. The coordinates must be within board bounds
        3. The cell must be empty

        If validation passes, the board is updated and the next player's turn
        begins. Win or draw conditions are then checked.

        Args:
            row: The row coordinate of the move.
            col: The column coordinate of the move.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is outside the board or on an occupied cell.
        """
        # Check if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a game that has ended")

        # Check if coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are outside the board")

        # Check if cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone on an occupied cell")

        # All validations passed, make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Continue playing - toggle current player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the game state, and prepares for a new game
        with the same first player.
        """
        self._board = Board(15)  # Reinitialize with default size
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game, if applicable.

        Returns:
            The winning player if the game was won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()