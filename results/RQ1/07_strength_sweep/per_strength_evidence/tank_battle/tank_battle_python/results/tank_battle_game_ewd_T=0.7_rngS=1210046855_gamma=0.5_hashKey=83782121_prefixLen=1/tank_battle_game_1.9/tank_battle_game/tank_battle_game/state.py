"""
Game state management module for the tank battle game.

This module implements the game state updates and management logic.
"""

from typing import Optional


class State:
    """Manages the overall game state including initialization, updates, and finalization."""
    
    def __init__(self, max_rounds: int = 1000) -> None:
        """Initialize the game state.
        
        Args:
            max_rounds: Maximum number of rounds before game ends
        """
        self._max_rounds = max_rounds
        self._current_round = 0
        self._game_over = False
        self._winner: Optional[str] = None
        
    def initialize(self) -> None:
        """Initialize the game state at the beginning of the game."""
        self._current_round = 0
        self._game_over = False
        self._winner = None
        
    def update(self) -> None:
        """Update the game state for the current round."""
        self._current_round += 1
        
    def update_collision(self) -> None:
        """Update the game state when a collision occurs."""
        # In a more complex game, this might handle scoring or other collision effects
        pass
        
    def should_end(self) -> bool:
        """Check if the game should end.
        
        Returns:
            True if the game should end, False otherwise
        """
        # End game if maximum rounds reached
        if self._current_round >= self._max_rounds:
            self._game_over = True
            return True
            
        # In a more complex game, this might check for win conditions
        return self._game_over
        
    def finalize(self) -> None:
        """Finalize the game state at the end of the game."""
        # In a more complex game, this might calculate final scores or display results
        pass
        
    def get_current_round(self) -> int:
        """Get the current round number.
        
        Returns:
            Current round number
        """
        return self._current_round
        
    def is_game_over(self) -> bool:
        """Check if the game is over.
        
        Returns:
            True if the game is over, False otherwise
        """
        return self._game_over
        
    def set_winner(self, winner: str) -> None:
        """Set the winner of the game.
        
        Args:
            winner: Name or identifier of the winning player/team
        """
        self._winner = winner
        
    def get_winner(self) -> Optional[str]:
        """Get the winner of the game.
        
        Returns:
            Winner of the game, or None if no winner yet
        """
        return self._winner