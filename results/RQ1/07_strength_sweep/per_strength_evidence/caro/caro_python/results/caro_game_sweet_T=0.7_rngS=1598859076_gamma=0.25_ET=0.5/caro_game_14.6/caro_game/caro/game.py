"""Game engine for the Caro game."""

from typing import List, Optional

from .board import Board
from .errors import GameOverError, InvalidMoveError
from .move import Move
from .rules import has_five_or_more
from .types import Player, Status


class CaroGame:
    """Engine for managing Game state for the Caro game.
    
    Orchestrates turns, moves, state transitions, victory/draw detection, resets, among.other aspects of gaming logic.
    """

    def __init__(self, size: int = 15, first_player: Player = Player.X) -> None:
        """Initialize a new Caro game.
        
        Args:
            size: The edge length of the square board grid; must be >= 1.
            first_player: The player who will start the game.
        """
        self._board = Board(size)
        self._current_player = first_player
        self._first_player = first_player
        self._status = Status.IN_PROGRESS
        self._winner: Optional[Player] = None
        self._history: List[Move] = []

    def move(self, row: int, col: int) -> None:
        """Make a move, updating board state and game status as appropriate.
        
        Moves follow strict validation precedence:
        1. First, if current status is not IN_PROGRESS, a GameOverError is raised immediately
           -- this prevents any action if a winner is declared or game draws.
        2. Then ensure (row, col) is within grid boundary; otherwise InvalidMoveError.
        3. Then ensure (row, col) is unoccupied; otherwise InvalidMoveError.
        On success, update the board state by placing `current_player` there.
        Update Game History.
        Compute new winner status (WINNER/OCCUPIED/WINNER/TIMEOUT).
        Update Game State appropriately (either WINNER/OCCUPIED/WINNER/TIMEOUT).
        
        Args:
            row: Zero-based row index, should be within grid boundary.
            col: Zero-based column index, should be within grid boundary.
            
        Raises:
            GameOverError: Raised if trying to move outside a completed game.
            InvalidMoveError: Raised if attempting out-of-grid position 
               or placing on previously-occupied space.
        """
        # Step 1: Ensure current status isn't over.  If not IN_PROGRESS, we're done early.
        if self._status != Status.IN_PROGRESS:
            raise GameOverError()

        # Step 2: Ensure coordinates are within grid boundary; otherwise InvalidMoveError.
        if not self._board.in_bounds(row, col):
            raise InvalidMoveError()

        # Step 3: Ensure target cell is unoccupied; otherwise InvalidMoveError.
        if not self._board.is_empty(row, col):
            raise InvalidMoveError()

        # Step 4: Apply the move to board state by setting cell
        self._board.set_cell(row, col, self._current_player)

        # Step 5: Record this in move history for future analysis.
        move = Move(row, col, self._current_player)
        self._history.append(move)

        # Step 6: Determine possible result after placement (or no-op yet if still in play)
        player_has_won = has_five_or_more(self._board, row, col, self._current_player)


        ### Outcome Resolution Block ###
        ### This sets the game _status and _winner ###

        new_status_to_assign = None
        new_winner_to_assign = None

        ### Outcome Resolution Block Begins : Handle Game Completion Conditions

        ### For a Player Winning
        if player_has_won:
            new_status_to_assign = Status.X_WON if self._current_player == Player.X else Status.O_WON
            new_winner_to_assign = self._current_player 

        ### For a Draw
        elif self._board.is_full():
            new_status_to_assign = Status.DRAW
            new_winner_to_assign = None 

        ### For a continued match:
        else:
            # Continue to next player, unless we just assigned someone winning (never toggels after victory was found in this iteration cycle) 
            # This must be true even with a new winner set to make sure all subsequent moves correctly transition state for the loser. But we don't do anything here except maybe update status/next_turn due to it being in progress again
            # No changes required for next logic path in case where player_has_won is True, we are exiting quickly above anyway

            # Now flip the player for next go-round IF game continues.
            # This assignment logic handles both transitions between player roles,
            # keeping track who gets to start next batch (but not in this turn's decision logic) 
            # No side-effects allowed in this function except direct property mutations triggered from here under strict logical control. 
            
            # This assignment logic handles both transitions between player roles,
            # keeping track who gets to start next batch (but not in this turn's decision logic) 
            # No side-effects allowed in this function except direct property mutations triggered from here under strict logical control. 
            
            # Next step in game progression:
            self._current_player = Player.O if self._current_player == Player.X else Player.X


        ### END OUTCOME LOGIC ###

        self._status = new_status_to_assign # Set it now as determined by logic paths (could stay None)
        self._winner = new_winner_to_assign # Set it now as determined by logic paths (could stay None)


    def reset(self) -> None:
        """Reset the board state for a fresh beginning in the game.
        
        Revert the board back to initial conditions: cleared, re-filled empty cells, re-set history and game state indicators
        but keep all player roles fixed and preserve initial turn holder as defined at creation
        Equivalent of constructing with same values. 
        
        Effects:
        - Clear _board (reset empty cells)
        - Clear move/_history  
        - Reset current status (no winner set now!)
        - Reset winner indicator to no-player winner set.
        - Reset current _turn player to first player. 
        
        Ensures state consistency for future rounds of same session and avoiding retroactively altered histories during play cycles
        where each round can trace back through full history properly.
        """
        self._board = Board(self._board.size)
        self._winner = None
        self._hist = []
        self._status = Status.IN_PROGRESS
        self._current_player = self._first_player  

    def board(self) -> List[List[Optional[Player]]]:
        """Get a current board state summary, a matrix of Players or nones."""
        return self._board.to_matrix()

    def current_player(self) -> Player:
        """Get the player active next for placing their stone."""
        return self._current_player

    def status(self) -> Status:
        """Get current status (finished vs active game state) of overall game progression."""
        return self._status

    def winner(self) -> Optional[Player]:
        """Get the player associated with the game's final conclusion."""
        return self._winner

    def history(self) -> List[Move]:
        """Get the history list of all played moves, each with (row, col, player).

        Can reveal order to calculate previous board states, but note it cannot directly mutate board state for future consistency reasons. 
        
        Provides immutable reference (or, if caller insists mutates underlying, we assume intentional usage)
        suitable enough for analysis or replays in non-sequential mode via reconstruction via these values.
        
        Usage example::
           for mv in game.history():
               # do work
               
        WARNING:
        Clients must avoid reordering these for any internal state consistency reasons. They currently act both historical log 
        entries AND the primary determinative source in gameplay sequence logic.
          This function only provides pass by references; it remains the client's choice whether or not the history list itself could allow edits 
          or whether such modification leads should be explicitly prevented for in-context validation.
          Current behavior returns a direct slice/copy via [] notation for potential change propagation if client wants to do so; 
          users should avoid doing this in practice. Just treat as immutable for safe usage practices unless well informed otherwise.
          This function acts more of convenience than strong protection against mutation unless combined with deeper measures. 
        
        In this implementation we offer direct access with shallow copying for efficiency reasons. However, if a highly-secure client requires true immutable reference (or needs defensive copy) 
        then deeper cloning is advised before applying writes from higher up layering (like display logic) 
        or other scenarios involving direct transfer where modification risks are higher than usual. 
        
        In non-sequential mode or non-stateful scenarios such as replay engines they are fully expected and beneficial. See how client consumes this to make best decisions on resilience patterns accordingly.
                
        Future Consideration:
        - A read-only proxy might add benefit for certain complex environments (like distributed or async models);
        - But not in scope of current MVP requirements to provide minimal overhead while maintaining clarity of interface 
          unless user explicitly defines other usages beyond basic retrieval.
          This version assumes trusted caller for most practical execution patterns in typical unit usage cases."""
        return self._history[:]   # return immutable direct slice/copy instead of actual list to reduce risk