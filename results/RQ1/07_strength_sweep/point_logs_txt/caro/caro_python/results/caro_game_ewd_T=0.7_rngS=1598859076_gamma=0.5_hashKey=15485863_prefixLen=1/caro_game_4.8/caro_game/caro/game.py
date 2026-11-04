"""Orchestration module for the Caro game logic."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro.

    Manages game state, validates moves, handles turns, and detects wins/draws.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The width and height of the square board. Default is 15.
            first_player: The player who starts the game. Default is Player.X.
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
            GameOverError: If the game has already ended (win/draw).
            InvalidMoveError: If the move is out of bounds or on an occupied cell.
        """
        # Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate that the coordinates are within the board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate that the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move by updating the board and history
        self._board.set_cell(row, col, self._current_player)
        self._history.append(Move(row, col, self._current_player))

        # Check for a win after placing the stone
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winning player and update game status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle the player since the game is now over
        elif self._board.is_full():
            # The game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue the game by switching to the other player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the starting player
        and status.
        """
        # Reset the board to an empty state
        self._board = Board(15)  # Reset to default size
        # Clear the history
        self._history.clear()
        # Reset the status
        self._status = Status.IN_PROGRESS
        # Reset the winner
        self._winner = None
        # Reset the current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player]]:
        """Get a snapshot of the current board state.

        Returns:
            A matrix representation of the board where each cell contains
            either a Player (if occupied) or None (if empty).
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
            The current game status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player:
        """Get the winning player if the game has ended.

        Returns:
            The player who won the game if it was won (Player.X or Player.O);
            otherwise returns None if it's a draw or still in progress.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A list of Move objects in the order they were made. Each move
            contains the row, column, and player information.
        """
        return self._history.copy()  # Return a copy to prevent mutation