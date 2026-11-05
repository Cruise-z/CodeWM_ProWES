""" orchestrator for the Caro game state management and validations."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Orchestrates the Caro game state transitions including moves, wins, draws, and resets."""

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.

        Args:
            size: The dimension of the square board (default 15).
            first_player: The player who starts the game (default Player.X).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a moveAttempt by the current player.

        Raises:
            GameOverError: If the game has already ended (won or drawn).
            InvalidMoveError: If the move is out-of-bounds or occupies an existing cell.
        """
        # Step 1: Validation - reject moves if game is over
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Validation - reject moves out of bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Validation - reject moves on occupied cells
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply successful move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 5: Check for win Condition
        if has_five_or_more(self._board, row, col, self._current_player):
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do **not** toggle player for the-winning move to match specification
            return

        # Step 6: Check for full board state -- tie
        if self._board.is_full():
            self._status = Status.DRAW
            return

        # Step 7: Advance to next player for nextturn
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        Clears the board, history, sets status back to IN_PROGRESS,
        winners to None, and sets the current player to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Optional[Player]]]:
        """Get a immutableSnapshot of theBoard contents.

        Returns:
            A new 2D list representing the current state of the board.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get thePlayer about tomake the next move.

        Returns:
            The current (active) player.
        """
        return self._current_player

    def status(self) -> Status:
        """Get theGamess-current game state.

        Returns:
            The current game status as defined by the Statusenumeration.
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get thePlayer who won, if anyone.

        Returns:
            The winning player for the Status if win has occurred;
            `None` is returnedotherwise for non-wins statuses(e.g.,IN_PROGRESS|DRAW).
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get thecomplete move history for the Gamethis current time.

        Returns:
            A shallow List.copyof the stored movements.Unmutator: returned object may bethereof if tests needed themmutablefor.
             any case: it must *preserve* its identity in caseit changes.
        """
        return self._history.copy()