"""
Game state management module for the tank battle game.

This module implements the game state update logic, tracking scores,
game status, and other relevant information.
"""

from typing import Dict, Any


class State:
    """
    Game state class for managing the overall game state.
    
    This class handles updating and maintaining game state information
    such as scores, game status, and other relevant data.
    """

    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._game_running = True
        self._scores: Dict[str, int] = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._game_over = False
        
    def update(self) -> None:
        """
        Update the game state.
        
        This method performs necessary updates to the game state each tick,
        such as checking win/lose conditions, updating scores, etc.
        """
        # In a more complex implementation, this might check for win/lose conditions
        # For now, we'll just ensure the game continues running
        if self._game_over:
            self._game_running = False
            
        # Placeholder for more complex state updates
        # This could include score updates, round management, etc.
        pass
    
    @property
    def game_running(self) -> bool:
        """Check if the game is currently running."""
        return self._game_running
        
    @property
    def scores(self) -> Dict[str, int]:
        """Get the current scores."""
        return self._scores.copy()  # Return a copy to prevent external modification
        
    @property
    def round_number(self) -> int:
        """Get the current round number."""
        return self._round_number
        
    @property
    def game_over(self) -> bool:
        """Check if the game is over."""
        return self._game_over
        
    def set_game_over(self) -> None:
        """Set the game state to over."""
        self._game_over = True
        
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._game_running = True
        self._scores = {"player": 0, "enemy": 0}
        self._round_number = 1
        self._game_over = False
        
    def increment_round(self) -> None:
        """Increment the round number."""
        self._round_number += 1
        
    def add_score(self, player: str, points: int) -> None:
        """
        Add points to a player's score.
        
        Args:
            player: The player identifier ('player' or 'enemy')
            points: Number of points to add
        """
        if player in self._scores:
            self._scores[player] += points