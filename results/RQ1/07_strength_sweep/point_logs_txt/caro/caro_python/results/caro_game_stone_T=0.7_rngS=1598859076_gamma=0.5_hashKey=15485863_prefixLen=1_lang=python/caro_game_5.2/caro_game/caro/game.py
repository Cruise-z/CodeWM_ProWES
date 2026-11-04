"""Orchestration engine for the Caro game."""

from typing import List, Optional
from .board import Board
from .move import Move
from .types import Player, Status
from .errors import InvalidMoveError, GameOverError
from .rules import has_five_or_more


class CaroGame:
    """The CaroGame engine orchestrates turns, validates moves, and manages game state.

    This class handles the core game logic including:
    - Validating moves according to the specified precedence
    - Tracking player turns and game status
    - Determining wins and draws
    - Maintaining move history
    - Resetting the game to its initial state
    """
    def __init__(
        self,
        size: int = 15,
        first_player: Player = Player.X
    ) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The width and height of the square board. Defaults to 15.
            first_player: Which player starts the game. Defaults to Player.X.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Process a player move at the given coordinates.

        Validation follows strict precedence:
        1. First checks if game is still in progress; raises GameOverError if not
        2. Then checks if move is within bounds; raises InvalidMoveError if not
        3. Then checks if cell is empty; raises InvalidMoveError if not
        4. Finally, if all validations pass:
            - Sets the cell on the board to the current player
            - Records the move in the history
            - Checks for a win or draw condition
            - Changes player if game continues

        Args:
            row: The zero-based row coordinate where the move is placed.
            col: The zero-based column coordinate where the move is placed.

        Raises:
            GameOverError: If the game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are out of bounds or the cell is occupied.
        """
        # Validate: Game must still be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate: Move is within the board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate: Cell is currently empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # All validations passed, now execute the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Check for a win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            # Board is full with no winner, so game is a draw
            self._status = Status.DRAW
        else:
            # Continue the game with the next player
            # Switch to the other player
            self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This clears:
        - All board pieces
        - History of moves
        - Winner information
        - Sets the status back to IN_PROGRESS
        - Restores first player as the starting player
        """
        # Reset the underlying board
        self._board = Board(15)  # Reset to the standard size
        # Clear the history
        self._history.clear()
        # Reset game status
        self._status = Status.IN_PROGRESS
        # Reset winner
        self._winner = None
        # Reset current player
        self._current_player = self._first_player

    def board(self) -> List[List[Player | None]]:
        """Return the current state of the board.

        Returns:
            A snapshot of the board represented as a 2D list containing
            Player instances or None for empty cells.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Return the player whose turn it currently is.

        Returns:
            The current active player (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> Status:
        """Return the current status of the game.

        Returns:
            The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Return the winning player, if any.

        Returns:
            The player who won the game (Player.X or Player.O), or None
            if there is no winner yet or if the game ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Return the list of all moves made in the game.

        Returns:
            A shallow copy of the list containing all moves made in the game,
            each move is a Move instance.
        """
        return self._history.copy()