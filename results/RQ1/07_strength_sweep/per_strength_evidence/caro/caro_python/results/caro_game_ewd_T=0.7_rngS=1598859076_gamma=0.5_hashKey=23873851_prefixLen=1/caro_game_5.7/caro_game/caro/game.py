"""Orchestration module for the Caro game engine."""

from typing import List, Optional, TYPE_CHECKING

if TYPE_CHECKING:
    from caro.board import Board
    from caro.move import Move
    from caro.types import Player, Status
    from caro.rules import has_five_or_more
    from caro.errors import InvalidMoveError, GameOverError


class CaroGame:
    """Main engine coordinating game state transitions and rule validation."""

    def __init__(
        self,
        size: int = 15,
        first_player: 'Player' = 'X'
    ) -> None:
        """Initialize the CaroGame engine.

        Args:
            size: The size of the square board (default is 15).
            first_player: Player who starts the game (default is X).
        
        Raises:
            ValueError: If size is less than 1.
        """
        from caro.board import Board
        from caro.types import Player, Status

        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: Optional['Player'] = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """Process a move by the current player.

        Validates the move against all rules and applies it if valid.
        Updates the game state accordingly.

        Raises:
            GameOverError: When trying to move while game already ended.
            InvalidMoveError: When the move violates any game rule.
        """
        from caro.types import Player, Status
        from caro.move import Move
        from caro.rules import has_five_or_more
        from caro.errors import InvalidMoveError, GameOverError

        # Check game state first
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Check board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Check cell occupation
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All checks passed; apply the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check win condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for next turn
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game state to its initial configuration.

        Board becomes empty, history is cleared, game state is IN_PROGRESS,
        and the starting player remains the same as originally initialized.
        """
        from caro.types import Player, Status

        self._board = self._board.__class__(self._board.size)  # Reinitializing board
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional['Player']]]:
        """Retrieve a snapshot of the current board state.

        Returns:
            A matrix representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """Retrieve the player whose turn it currently is.

        Returns:
            The current active Player.
        """
        return self._current_player

    def status(self) -> 'Status':
        """Retrieve the current game status.

        Returns:
            The current Status (IN_PROGRESS, X_WON, O_WON or DRAW).
        """
        return self._status

    def winner(self) -> Optional['Player']:
        """Retrieve the player who won the last game if applicable.

        Returns:
            Player who won the game if status was a win, otherwise None.
        """
        return self._winner

    def history(self) -> List['Move']:
        """Retrieve a snapshot of all executed moves in order.

        Returns:
            A shallow copy of all the recorded moves.
        """
        # Using slicing to create a new list, avoiding mutation of internals
        return self._history[:]