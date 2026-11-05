"""Orchestration engine for the Caro game implementing core game logic."""

from typing import List,Final
from .board import Board
from .move import Move
from .types import Player,Status
from .errors import InvalidMoveError,GameOverError
from .rules import has_five_or_more


class CaroGame:
    """Main game engine that manages state, validates moves, and controls gameplay.
    
    This class encapsulates the core game mechanics including:
    - Turn taking between players
    - Move validation with proper precedence
    - Win/draw condition detection
    - Game history tracking
    - Reset functionality
    """
    
    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The width and height of the square board. Must be >= 1.
            first_player: Which player starts the game. Defaults to Player.X.
            
        Raises:
            ValueError: If the board size is less than 1.
        """
        self._board: Final[Board] = Board(size)
        self._current_player: Final[Player] = first_player
        self._first_player: Final[Player] = first_player
        self._status: Final[Status] = Status.IN_PROGRESS
        self._winner: Player | None = None
        self._history: Final[List[Move]] = []
    
    def move(self, row: int, col: int) -> None:
        """Process a player move at the specified coordinates.
        
        Validation follows strict precedence:
        1) If game is not IN_PROGRESS, raise GameOverError
        2) If coords are out of bounds, raise InvalidMoveError
        3) If cell is occupied, raise InvalidMoveError
        4) Otherwise, make the move and update game state

        Args:
            row: The row coordinate where the move is attempted
            col: The column coordinate where the move is attempted
            
        Raises:
            GameOverError: If the game has already ended (won or drawn)
            InvalidMoveError: If the coordinates are out of bounds or occupied
        """
        # Validate: Game must be in progress
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()
        
        # Validate: Cell is within bounds
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()
        
        # Validate: Cell is empty
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()
        
        # All validations passed - make the move
        self._board.set_cell(row, col, self._current_player)
        move = Move(row, col, self._current_player)
        self._history.append(move)
        
        # Check for win
        if has_five_or_more(self._board, row, col, self._current_player):
            # Determine win status
            if self._current_player == Player.X:
                self._status = Status.X_WON
            else:
                self._status = Status.O_WON
            self._winner = self._current_player
        else:
            # Not a win - check for draw
            if self._board.is_full():
                self._status = Status.DRAW
                self._winner = None
            else:
                # Continue game - switch to other player
                if self._current_player == Player.X:
                    self._current_player = Player.O
                else:
                    self._current_player = Player.X
    
    def reset(self) -> None:
        """Reset the game to its initial state.
        
        This clears the board, resets the history, and prepares for a new game
        with the same first player.
        """
        # Reset the underlying board
        # We recreate it since the constructor does all necessary validation
        # and ensures the grid is properly initialized
        self._board = Board(self._board.size)
        # Clear game history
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
            A snapshot of the internal game board as a 2D list.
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
            The current Status (IN_PROGRESS, X_WON, O_WON, or DRAW).
        """
        return self._status
    
    def winner(self) -> Player | None:
        """Return the winning player if the game has ended in victory.
        
        Returns:
            The player who won (Player.X or Player.O) if game status indicates a win,
            otherwise None.
        """
        return self._winner
    
    def history(self) -> List[Move]:
        """Return the history of all moves made in the current game.
        
        Returns:
            A shallow copy of the list containing all moves made in the game so far.
        """
        return self._history.copy()