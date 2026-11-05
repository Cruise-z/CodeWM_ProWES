"""Orchestration module for the Caro game logic."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro game.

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
        self._winner: Player = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row coordinate where the move is made.
            col: The column coordinate where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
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
        new_move = Move(row, col, self._current_player)
        self._history.append(new_move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Set win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Set draw status
            self._status = Status.DRAW
        else:
            # Continue the game - switch to the next player
            # We don't need to explicitly toggle if we just finished the last check
            # since we know we are still in progress
            pass

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the initial game state.
        """
        # Reset the board to empty
        self._board = Board(self._board.size)

        # Clear the history
        self._history.clear()

        # Reset game status
        self._status = Status.IN_PROGRESS
        self._winner = None

        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player]]:
        """Get a snapshot of the current board state.

        Returns:
            A matrix representation of the board (deep copy of grid)
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status
        """
        return self._status

    def winner(self) -> Player:
        """Get the winning player if the game has ended.

        Returns:
            The player who won, or None if there's no winner yet (still in progress or drawn game)
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the history of all moves made in the game.

        Returns:
            A list containing all moves made in the order they were played
        """
        return self._history[:]