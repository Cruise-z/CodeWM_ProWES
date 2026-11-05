"""Game engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the game state, moves, and win conditions."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize the game with a board and starting player.

        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: The player to start the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move according to the game rules and updates the game state.
        Raises InvalidMoveError if the move is invalid or GameOverError if the game
        is already finished.

        Args:
            row: The row index where the player wants to place a stone.
            col: The column index where the player wants to place a stone.

        Raises:
            GameOverError: If the game has already ended.
            InvalidMoveError: If the move is out of bounds or the cell is occupied.
        """
        # Check if game is over before validating the move
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate move position
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
            # Do not toggle player when game ends
            return

        # Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            # Do not toggle player when game ends
            return

        # Toggle player for next turn
        self._current_player = (
            Player.O if self._current_player == Player.X else Player.X
        )

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, resets the history, sets the status back to IN_PROGRESS,
        clears the winner, and sets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the board state.

        Returns:
            A deep copy of the board's grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player who is currently making a move.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current status of the game.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winner if the game has ended.

        Returns:
            The winning player if the game ended in a win, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of moves.

        Returns:
            A list of moves made in the game so far.
        """
        return self._history[:]