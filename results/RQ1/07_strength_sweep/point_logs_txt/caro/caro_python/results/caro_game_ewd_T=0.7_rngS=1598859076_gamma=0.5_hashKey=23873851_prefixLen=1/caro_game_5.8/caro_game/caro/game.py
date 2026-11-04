"""Orchestration engine for the Caro game."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status

from caro.board import Board
from caro.move import Move
from caro.types import Player, Status
from caro.rules import has_five_or_more
from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Orchestrates the Caro game state and logic.

    Manages game turns, validates moves, handles win/draw conditions, 
    updates the board and history, and resets the game state.
    """

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

        Args:
            size: The size of the square board (default is 15).
            first_player: Player who starts the game (default is X).
        
        Raises:
            ValueError: If size is less than 1.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move at the specified position.

        Validates the move against game state and board constraints, then 
        updates the game state accordingly.

        Args:
            row: Target row position to place the stone.
            col: Target column position to place the stone.
            
        Raises:
            GameOverError: When trying to move while game is already over.
            InvalidMoveError: When the move violates basic constraints 
                              (out-of-bounds, already occupied).
        """
        # 1) Validate game state - must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2) Validate bounds 
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3) Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        self._board.set_cell(row, col, self._current_player)
        move_record = Move(row, col, self._current_player)
        self._history.append(move_record)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner determined, game ends!
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board full, game ends in a draw
            self._status = Status.DRAW
        else:
            # Continue playing, toggle to opponent
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to a new game with same settings."""
        # Re-initialize board to clear state
        self._board = Board(self._board.size)
        # Reset game state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        # Clear history
        self._history = []

    def board(self) -> List[List[Optional['Player']]]:
        """Retrieve a snapshot of current board state.
        
        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve current player making next move.
        
        Returns:
            Player who should make the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game status.
        
        Returns:
            Status indicating current game state.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner if game has ended in a win.
        
        Returns:
            Player who won if game was won, otherwise None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve history of all valid moves played.
        
        Returns:
            List of Move objects representing the move history.
        """
        # Return a shallow copy to prevent external mutation
        return self._history.copy()