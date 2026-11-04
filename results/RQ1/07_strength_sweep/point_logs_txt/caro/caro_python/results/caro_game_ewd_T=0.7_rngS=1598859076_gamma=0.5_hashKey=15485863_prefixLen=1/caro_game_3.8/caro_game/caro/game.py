"""Orchestration module for the Caro game logic."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Main engine for managing Caro game state and transitions."""

    def __init__(
        self, 
        size: int = 15, 
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board. Must be at least 1.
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

        Validation order:
        1) If status != IN_PROGRESS: raise GameOverError before any other check
        2) If not board.in_bounds(row, col): raise InvalidMoveError
        3) If not board.is_empty(row, col): raise InvalidMoveError
        On success: board.set_cell(row, col, _current_player),
                    append Move to history,
                    check for win/draw condition,
                    update status and winner appropriately,
                    toggle player if game continues

        Args:
            row: The row coordinate where the move is made
            col: The column coordinate where the move is made

        Raises:
            GameOverError: If the game has already ended
            InvalidMoveError: If the move is out of bounds or occupied
        """
        # Validate: Game must still be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Move must be within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell must be empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed; make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine winner based on current player
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
            # Do not toggle player since game ends here
        elif self._board.is_full():
            # Board is full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue game; toggle player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Restores the board to empty, clears history, resets status to IN_PROGRESS,
        clears winner, and restores the first player as the current player.
        """
        # Reset internal state
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a snapshot of the current board state.

        Returns:
            A 2D list representing the board state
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

    def winner(self) -> Optional[Player]:
        """Get the winner of the game if it has been won.

        Returns:
            The winning player if game is won, otherwise None
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get a copy of the move history.

        Returns:
            A shallow copy of the list of moves made in the game
        """
        return self._history.copy()