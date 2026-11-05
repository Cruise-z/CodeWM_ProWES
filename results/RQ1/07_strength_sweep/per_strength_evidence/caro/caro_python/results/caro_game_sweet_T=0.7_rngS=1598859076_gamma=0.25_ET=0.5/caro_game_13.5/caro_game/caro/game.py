"""Game engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for managing Caro game state and validation rules."""

    def __init__(
        self, size: int = 15, first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The edge length of the square board. Defaults to 15.
            first_player: The player who will make the first move. Defaults to Player.X.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move for the current player at the specified coordinates.

        Rules:
        1. If the game is NOT_IN_PROGRESS, raise GameOverError.
        2. If the coordinates are out of bounds, raise InvalidMoveError.
        3. If the cell is NOT empty, raise InvalidMoveError.
        4. Otherwise, place the player's stone,
           check for victory,
           update status and winner if applicable,
           or check for draws,
           or switch players as appropriate.

        Args:
            row: The row indexwhere the move is made
            col: The column index where the move is made

        Raises:
            GameOverError: If the game state is not IN_PROGRESS.
            InvalidMoveError: If the move is invalid due to bounds or occupation.
        """
        # Step 1: Ensure game is in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validate move position bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validate move position is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = (
                Status.X_WON if self._current_player == Player.X else Status.O_WON
            )
            self._winner = self._current_player
            # Do not toggle player on win
            return

        # Step 6: Check for draw
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 7: Switch current player
        self._current_player = (
            Player.O if self._current_player == Player.X else Player.X
        )

    def reset(self) -> None:
        """Reset the game to its initial state.""" 
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A new 2D list representing the board state.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player to make the next move.

        Returns:
            The current (active) player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player who won, if any.

        Returns:
            The winning player, or None if still in progress or drawn.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made in the game.

        Returns:
            A shallow copy of the history list.
        """
        return self._history.copy()