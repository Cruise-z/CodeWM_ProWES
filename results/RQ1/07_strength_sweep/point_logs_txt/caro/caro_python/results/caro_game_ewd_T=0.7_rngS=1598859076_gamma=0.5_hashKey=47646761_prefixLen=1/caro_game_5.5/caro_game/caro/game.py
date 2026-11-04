"""
Orchestration engine for the Caro game.

This module implements the CaroGame class which coordinates the game mechanics,
including move validation, turn management, win detection, and game state transitions.
"""

from typing import List, TYPE_CHECKING

if TYPE_CHECKING:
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
    Orchestration engine for a Caro game instance.
    
    This class manages the overall game state including the board,
    current player, game status, and move history, while implementing
    game rules and validation logic.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """
        Initialize a new CaroGame with specified parameters.
        
        Args:
            size: The dimension of the square game board (default is 15).
            first_player: The player to make the first move (default is Player.X).
            
        Raises:
            ValueError: If board size is less than 1.
        """
        self._board: Board = Board(size)
        self._current_player: Player = first_player
        self._first_player: Player = first_player
        self._status: Status = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """
        Execute a move for the current player at the specified position.
        
        This method performs validation according to strict precedence rules:
        1. Check if game has already ended (GameOverError).
        2. Check board bounds (InvalidMoveError).
        3. Check if cell is occupied (InvalidMoveError).
        
        On successful validation, updates the board and determines game outcomes:
        - Win detection: if five or more stones in a row, game ends and winner is set.
        - Draw condition: if board fills without winner, game becomes draw.
        - Normal turn: if not game end, switch player and continue.
        
        Args:
            row: The zero-based row index of the cell where move is attempted.
            col: The zero-based column index of the cell where move is attempted.
            
        Raises:
            GameOverError: If attempt is made to play in a completed game.
            InvalidMoveError: If move is out of bounds or occupies a non-empty cell,
                             but only when the game is in progress.
        """
        # Step 1: Game over validation - Must happen BEFORE any other checks 
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Step 2 & 3: Boundary check and occupancy check 
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # Step 4: Execute move 
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Step 5: Evaluate Win Condition  
        if has_five_or_more(self._board, row, col, self._current_player):
            # Winner declared, game status updated accordingly. Player not toggled.  
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Step 6: Evaluate Draw condition
            if self._board.is_full():
                self._status = Status.DRAW 
            else:
                # Step 7: Toggle player since no win or draw
                # Current player did not win, so toggle
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X

    def reset(self) -> None:
        """
        Reset the game to initial state.
        
        This method clears the board, resets history, winner, and status,
        and restores first player as the current active player.
        """
        self._board = Board(self._board.size)
        self._current_player = self._first_player
        self._status = Status.IN_PROGRESS
        self._winner = None
        self._history = []

    def board(self) -> List[List["Player | None"]]:
        """
        Return a snapshot of the current game board.
        
        Returns:
            A deep copy of the internal grid representation for external observation.
        """
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """
        Return the player whose turn it currently is.
        
        Returns:
            The Player (Player.X or Player.O) currently making a move.
        """
        return self._current_player

    def status(self) -> Status:
        """
        Return the current game status.
        
        Returns:
            The Status enumeration indicating the current game condition
            (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status

    def winner(self) -> Player | None:
        """
        Return the player who won the game.
        
        This method should only be called when the status is X_WON or O_WON.
        In other cases (IN_PROGRESS or DRAW), returns None.
        
        Returns:
            Player who won or None.
        """
        return self._winner

    def history(self) -> List[Move]:
        """
        Return the history of moves made in the current game.
        
        This method provides read access to past moves without exposing
        mutable internals.
        
        Returns:
            Shallow copy of the move history to prevent external modification.
        """
        return self._history.copy()