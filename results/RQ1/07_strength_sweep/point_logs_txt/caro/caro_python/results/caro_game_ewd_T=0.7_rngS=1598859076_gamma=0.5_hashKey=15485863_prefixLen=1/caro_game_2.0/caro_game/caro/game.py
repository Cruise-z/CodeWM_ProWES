"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine orchestrating the Caro game logic.

    This class manages the game state, validates moves, handles turn switching,
    detects wins and draws, and maintains game history.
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
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified coordinates.

        Args:
            row: The row index where the move is made.
            col: The column index where the move is made.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is invalid (out-of-bounds or occupied cell).
        """
        # Validate that the game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate that the move is within the board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate that the cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move by updating the board
        self._board.set_cell(row, col, self._current_player)
        
        # Record the move in history
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine the winner based on the current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since the game has ended
        else:
            # Check if the board is full (draw)
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Switch to the other player
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears the board, resets the history, and restores the initial game state.
        """
        # Reset the board to empty
        self._board = Board(self._board.size)
        # Clear the history
        self._history.clear()
        # Reset game state
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Reset current player to first player
        self._current_player = self._first_player

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A deep copy of the board represented as a list of lists.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player whose turn it currently is.

        Returns:
            The current active player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has been won.

        Returns:
            The winning player if the game has ended with a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()