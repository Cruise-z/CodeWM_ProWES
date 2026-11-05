"""
Orchestration engine for the Caro game implementation.

This module contains the CaroGame class which orchestrates the game flow,
managing player turns, validating moves, checking for wins/draws, and
maintaining game state.

The engine ensures proper validation precedence and handles state transitions
according to the Caro rules.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
    # This is only for type checking purposes
    from .board import Board
    from .move import Move
    from .types import Player, Status

from .board import Board
from .move import Move
from .types import Player, Status
from .rules import has_five_or_more
from .errors import InvalidMoveError, GameOverError


class CaroGame:
    """
    Orchestration engine for a Caro (Five in a Row) game.
    
    This class manages the overall game state, including the board,
    current player, game status, and move history. It enforces game rules
    and handles player turns and game outcomes.
    """
    
    def __init__(self, size: int = 15, first_player: 'Player' = Player.X):
        """
        Initialize a new CaroGame instance.
        
        Args:
            size (int): The dimension of the square board. Defaults to 15.
            first_player (Player): The player who starts the game. Defaults to Player.X.
        """
        self._board: 'Board' = Board(size)
        self._current_player: 'Player' = first_player
        self._first_player: 'Player' = first_player
        self._status: 'Status' = Status.IN_PROGRESS
        self._winner: 'Player | None' = None
        self._history: List['Move'] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move by the current player at the specified coordinates.
        
        This method handles move validation according to strict precedence:
        1. Check if game is already over (GameOverError)
        2. Check if move is within board bounds (InvalidMoveError)
        3. Check if target cell is empty (InvalidMoveError)
        4. Execute the move if valid:
           - Update the board with the player's marker
           - Record the move in history
           - Check for a winning condition
           - Handle win/draw state changes and turn switching
           
        Args:
            row (int): Zero-based row index of the target cell.
            col (int): Zero-based column index of the target cell.
            
        Raises:
            GameOverError: If the current game status is not IN_PROGRESS.
            InvalidMoveError: If the move is out of bounds or targets an occupied cell.
        """
        # Step 1: Game over check - raise GameOverError before any other checks
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Step 2: Boundary check - raise InvalidMoveError for out of bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Step 3: Occupancy check - raise InvalidMoveError for occupied cell
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # Step 4a: Execute the move by updating board and adding to history
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 4b: Check for a winning condition
        if has_five_or_more(self._board, row, col, self._current_player):
            # Win detected
            self._status = Status.X_WON if self._current_player == Player.X else Status.O_WON
            self._winner = self._current_player
            # Do NOT toggle player since the game has ended
        else:
            # Continue playing
            # Step 4c: Check for a draw
            if self._board.is_full():
                self._status = Status.DRAW
            else:
                # Step 4d: Toggle player and continue
                self._current_player = Player.O if self._current_player == Player.X else Player.X

    def reset(self) -> None:
        """
        Reset the game to its initial state.
        
        This method clears the board, resets the history, resets the status to 
        IN_PROGRESS, clears any winner, and restores the starting player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List['Player | None']]:
        """
        Get a snapshot of the current board state.
        
        Returns:
            list[list[Player | None]]: A deep copy of the board's grid.
        """
        return self._board.to_matrix()

    def current_player(self) -> 'Player':
        """
        Get the player whose turn it currently is.
        
        Returns:
            Player: The player whose turn it currently is (Player.X or Player.O).
        """
        return self._current_player

    def status(self) -> 'Status':
        """
        Get the current status of the game.
        
        Returns:
            Status: The current game status (IN_PROGRESS, X_WON, O_WON, DRAW).
        """
        return self._status

    def winner(self) -> 'Player | None':
        """
        Get the player who won the game, if any.
        
        Returns:
            Player | None: The winning player if the status is X_WON or O_WON;
            None otherwise.
        """
        return self._winner

    def history(self) -> List['Move']:
        """
        Get a shallow copy of the move history.
        
        Returns:
            list[Move]: A shallow copy of the list containing all the recorded moves.
        """
        return self._history.copy()