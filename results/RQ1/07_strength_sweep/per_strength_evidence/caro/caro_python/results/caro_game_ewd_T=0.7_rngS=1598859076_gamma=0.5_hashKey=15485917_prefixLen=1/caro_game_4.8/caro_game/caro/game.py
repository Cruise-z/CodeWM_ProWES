"""Orchestration engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Core game engine for the Caro game.

    This class orchestrates game state management including board updates,
    move validation, win/draw detection, and player turn management.

    Attributes:
        _board: The underlying game board representation.
        _current_player: The player whose turn is currently active.
        _first_player: The player who started the game.
        _status: The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        _winner: The winning player, if any; None otherwise.
        _history: A list of all moves made during the game.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new CaroGame.

        Args:
            size: The dimension of the square board (size x size). Must be >= 1.
            first_player: The player who starts the game (Player.X or Player.O).
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Execute a move for the current player at the specified coordinates.

        The method implements strict validation precedence:
        1. First checks if the game status is IN_PROGRESS; raises GameOverError if not.
        2. Then verifies that the coordinates are within board boundaries; raises
           InvalidMoveError if they aren't.
        3. Finally, confirms that the cell at the specified location is empty;
           raises InvalidMoveError if it's not.

        On successful validation:
        - Updates the board with the current player's stone at the specified location.
        - Records the move in the history.
        - Checks if this move resulted in a win condition using rules.
        - If there's a win:
            - Updates status to X_WON or O_WON accordingly.
            - Sets _winner to the winning player.
            - Does NOT toggle player (because the game ends here).
        - If no win:
            - Checks if the board is now full, indicating a draw;
              if so, sets status to DRAW.
            - Otherwise toggles _current_player, keeping the state as IN_PROGRESS.
        - Raises InvalidMoveError if any of the checks fail.

        Args:
            row: The row index of the cell to place the stone in.
            col: The column index of the cell to place the stone in.

        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the coordinates are invalid or the cell isn't empty.

        Postcondition:
            The board reflects the updated state. If the game ends due to a win or draw,
            the appropriate status flag is set and move history is finalised.
        """
        # Check if it's legal to make another move
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Validate board boundaries
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Validate the cell is currently empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Now apply the move
        self._board.set_cell(row, col, self._current_player)
        
        # Record move
        self._history.append(Move(row, col, self._current_player))

        # Check for win condition using new rule function
        if has_five_or_more(self._board, row, col, self._current_player):
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        elif self._board.is_full():
            self._status = Status.DRAW
        else:
            # Toggle player for the next turn if still IN_PROGRESS
            if self._current_player == Player.X:
                self._current_player = Player.O
            else:
                self._current_player = Player.X

    def reset(self) -> None:
        """Reset the game to its initial state.

        This method clears the board to empty state, resets the history, sets the
        status back to IN_PROGRESS, and resets the current player to the first
        player.

        Postcondition:
            The board is completely cleared.
            The history is emptied.
            The status is set to Status.IN_PROGRESS.
            The current player is set back to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history.clear()

    def board(self) -> List[List[Optional[Player]]]:
        """Get the current board state as a matrix.

        Returns:
            A deep copy of the current board represented as a 2D array of players or None.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the current player.

        Returns:
            The player (Player.X or Player.O) whose turn is currently active.
        """
        return self._current_player

    def status(self) -> Status:
        """Get the current game status.

        Returns:
            The current game status (Status.IN_PROGRESS, Status.X_WON,
            Status.O_WON, or Status.DRAW).
        """
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the winning player, if any.

        Returns:
            The winning player (Player.X or Player.O), or None if nobody has won.
        """
        return self._winner

    def history(self) -> List[Move]:
        """Get the history of all moves made during the game.

        Returns:
            A shallow copy of the history list containing Move objects.
        """
        return self._history[:]