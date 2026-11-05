"""
Orchestration engine for the Caro (Gomoku) game.

This module implements the CaroGame class, which coordinates the gameplay
by managing the board state, player turns, move validation, win detection,
and game reset functionality.
"""

from typing import List, TYPE_CHECKING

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
    """
    Orchestration engine for the Caro (Gomoku) game.

    This class manages the overall game state, including the board,
    current player, game status, and move history. It handles move validation,
    turn management, win detection, and game reset operations.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame instance.

        Args:
            size: The dimension of the square game board (defaults to 15).
            first_player: The player to make the first move (defaults to Player.X).
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a player's move at the specified coordinates.

        This method performs validation in the following precedence:
        1. Check if the game is still in progress; raise GameOverError if not
        2. Check if the target position is within board bounds; raise InvalidMoveError if not
        3. Check if the target cell is empty; raise InvalidMoveError if not

        If all validations pass:
        - Updates the board with the player's stone
        - Records the move in the history
        - Checks for a winning condition
        - Updates game status and winner if appropriate
        - Switches to the next player if the game continues

        Args:
            row: The target row index (zero-based).
            col: The target column index (zero-based).

        Raises:
            GameOverError: If attempt is made to play after game has ended.
            InvalidMoveError: If move is out of bounds or targets an occupied cell.
        """
        # Step 1: Check if game is still in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError("Cannot make a move in a completed game")
        
        # Step 2: Validate board bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError("Position is out of board bounds")
        
        # Step 3: Validate cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError("Target cell is already occupied")
        
        # Perform the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for a winning condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # A player has won
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do not switch player after a win
            return
        
        # If no win, check for a draw
        if self._board.is_full():
            self._status = Status.DRAW
            return
        
        # Game continues; switch player
        self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.

        This method clears the board, resets the history, sets game status to
        IN_PROGRESS, clears any winner information, and resets the current player
        to the first player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List[Player | None]]:
        """
        Get a snapshot of the current board state.

        Returns:
            A deep copy of the board as a 2D list.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Get the player whose turn it currently is.

        Returns:
            The Player (Player.X or Player.O) whose turn it is.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Get the current game status.

        Returns:
            The Status (IN_PROGRESS, X_WON, O_WON, or DRAW) of the game.
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Get the player who has won, if any.

        Returns:
            The winning Player (Player.X or Player.O) if the game has been won,
            or None if the game is still in progress or ended in a draw.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Get the history of moves made in the current game.

        Returns:
            A shallow copy of the move history list.
        """
        return self._history.copy()