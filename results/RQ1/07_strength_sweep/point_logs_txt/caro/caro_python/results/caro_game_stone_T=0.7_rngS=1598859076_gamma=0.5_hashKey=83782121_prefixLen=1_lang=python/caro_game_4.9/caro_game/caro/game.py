"""
Engine implementation for the Caro game.

This module implements the CaroGame class, which orchestrates the game state
transitions, move validation, win/draw detection, and history tracking.
"""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Represents the Caro game engine.

    This class manages the game state, handles moves, enforces validation
    rules, and determines win/draw conditions.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize the Caro game with the specified board size and first player.

        Args:
            size: The size of the square board. Defaults to 15.
            first_player: The player who goes first. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the given coordinates.

        This method handles the complete game logic for making a move,
        including validation, board update, win/draw detection, and
        current player switching.

        Args:
            row: The row coordinate where the move is to be placed.
            col: The column coordinate where the move is to be placed.

        Raises:
            GameOverError: If the game has already ended (won or draw).
            InvalidMoveError: If the move is out-of-bounds or on an occupied cell.
        """
        # Check if the game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a game that has ended")

        # Validate coordinates are within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Move coordinates are out of bounds")

        # Validate the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Cannot place a stone on an occupied cell")

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Don't switch player as game is over
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Switch to the next player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board, resets history, winner, and status,
        and restores the first player as the current player.
        """
        # Reset the board to initial state
        self._board = Board(self._board._size)
        
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A matrix representation of the board grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current active player.

        Returns:
            The player who is currently required to make a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game (in progress, win, draw).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game.

        Returns:
            The winning player if the game was won, None otherwise.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list of all moves made in the game.
        """
        return self._history.copy()