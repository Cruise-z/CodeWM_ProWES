"""Orchestration module for the Caro game logic."""

from typing import List
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine for Caro.

    Manages game state, validates moves, handles turns,
    detects wins and draws, and maintains move history.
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
            row: The row coordinate where the move is made
            col: The column coordinate where the move is made

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is out of bounds or on an occupied cell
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

        # Check for a win after placing the piece
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winning player and update game status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # The game ends in a draw because the board is full
            self._status = Status.DRAW
        else:
            # Continue the game by switching players
            # The current player alternates since there's no win or draw yet
            # Switch to the other player
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the starting player
        to the first player. Game status is set back to IN_PROGRESS.
        """
        # Reset the board to an empty state
        # We create a fresh Board instance rather than clearing the existing one
        # to ensure we have a clean, properly initialized board with correct size
        self._board = Board(self._board.size)

        # Clear the history
        self._history.clear()

        # Reset the status
        self._status = Status.IN_PROGRESS

        # Reset the winner
        self._winner = None

        # Reset the current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player]]:
        """Return the current state of the board.

        Returns:
            A snapshot of the internal game board represented as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current state of the game (IN_PROGRESS, X_WON, O_WON, or DRAW)
        """
        return self._status

    def winner(self) -> Player:
        """Return the winning player if the game has ended.

        Returns:
            The player who won the game if there was a winner, else None
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the history of all moves made in the game.

        Returns:
            A shallow copy of the list containing all moves made in the game
        """
        return self._history.copy()