"""Orchestration module for the Caro game engine."""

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
    """Main engine class for the Caro game."""

    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize the CaroGame.

        Args:
            size: The size of the square board (default is 15).
            first_player: Player who starts the game (default is Player.X).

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

        Validates the move against all rules and performs the move if valid.
        Updates the game state accordingly.

        Args:
            row: Target row position for the move.
            col: Target column position for the move.

        Raises:
            GameOverError: When trying to move while the game is already over.
            InvalidMoveError: When the move position is out-of-bounds or
                             the target cell is already occupied.

        Note:
            This function modifies the internal game state.
        """
        # 1st validation: Prevent moves when game is already over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # 2nd validation: Is target position out-of-bounds?
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # 3rd validation: Is target cell already occupied?
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; proceed with move
        # Place player piece
        self._board.set_cell(row, col, self._current_player)

        # Record this move
        move_record = Move(row, col, self._current_player)
        self._history.append(move_record)

        # Check win conditions
        # If this move resulted in a win, set appropriate status & winner, then stop player switching
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
                self._winner = Player.X
            else:
                self._status = Status.O_WON
                self._winner = Player.O
        # Otherwise check if the move caused a draw due to board being full
        elif self._board.is_full():
            self._status = Status.DRAW
        # Otherwise just continue playing with next player
        else:
            # Switch to opponent
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state.

        Resets the board to all None cells,
        clears the move history,
        sets the current status back to IN_PROGRESS,
        and resets the current player back to first_player.
        """
        # Re-initialize board to default
        self._board = Board(self._board.size)

        # Clear history and winner info
        self._history = []
        self._winner = None

        # Restore initial state
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS

    def board(self) -> List[List[Optional['Player']]]:
        """Provide a snapshot of current board.

        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Retrieve current active player.

        Returns:
            Player who has the next move.
        """
        return self._current_player

    def status(self) -> Status:
        """Retrieve current game state.

        Returns:
            Status indicating ongoing, won by X, won by O, or draw.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Retrieve winner, if game was won.

        Returns:
            Player who won the game or None if game isn’t finished yet,
            or if the game resulted in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Retrieve move history.

        Returns:
            A list containing all the recorded moves in order.
        """
        # Return a shallow copy to prevent external mutation of history list.
        # The Move class is frozen so contents cannot be modified, but
        # copying the list avoids potential issues if this ever becomes a regular class.
        return self._history.copy()