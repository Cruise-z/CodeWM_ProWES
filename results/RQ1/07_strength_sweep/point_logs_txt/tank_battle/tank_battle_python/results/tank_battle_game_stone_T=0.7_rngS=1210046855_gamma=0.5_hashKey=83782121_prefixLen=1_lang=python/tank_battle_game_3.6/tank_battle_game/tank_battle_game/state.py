"""
Game state management module for the tank battle game.

This module implements the State class which handles updating and managing
the overall game state including scores, health, and game status.
"""

from typing import Dict, Any, Optional


class State:
    """Manages the overall game state including scores, health, and game status."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._scores: Dict[str, int] = {}
        self._health: Dict[str, int] = {}
        self._game_status: str = "waiting"  # waiting, playing, paused, ended
        self._round_number: int = 1
        self._max_rounds: int = 5
    
    def update(self, tank_id: str, action: str, data: Optional[Dict[str, Any]] = None) -> None:
        """Update game state based on actions taken by tanks.
        
        Args:
            tank_id: Unique identifier for the tank
            action: Type of action performed (e.g., "move", "fire", "hit", "destroy")
            data: Additional data related to the action
        """
        # Initialize tank state if not already present
        if tank_id not in self._scores:
            self._scores[tank_id] = 0
        if tank_id not in self._health:
            self._health[tank_id] = 100
        
        # Handle different actions
        if action == "hit":
            # Decrease health when hit
            if self._health[tank_id] > 0:
                self._health[tank_id] -= 10
                # Increase score for successful hit
                self._scores[tank_id] += 10
                
        elif action == "destroy":
            # Decrease health significantly when destroyed
            self._health[tank_id] = 0
            # Award points for destruction
            self._scores[tank_id] += 50
            
        elif action == "fire":
            # Decrease health for firing (optional, could represent ammunition)
            if self._health[tank_id] > 0:
                self._health[tank_id] -= 1
                
        elif action == "move":
            # Small penalty for moving
            if self._health[tank_id] > 0:
                self._health[tank_id] -= 1
                
        # Check if game should end
        self._check_game_end()
    
    def get_score(self, tank_id: str) -> int:
        """Get the score for a specific tank.
        
        Args:
            tank_id: Unique identifier for the tank
            
        Returns:
            int: Current score for the tank
        """
        return self._scores.get(tank_id, 0)
    
    def get_health(self, tank_id: str) -> int:
        """Get the health for a specific tank.
        
        Args:
            tank_id: Unique identifier for the tank
            
        Returns:
            int: Current health for the tank
        """
        return self._health.get(tank_id, 0)
    
    def get_game_status(self) -> str:
        """Get the current game status.
        
        Returns:
            str: Current game status ("waiting", "playing", "paused", "ended")
        """
        return self._game_status
    
    def set_game_status(self, status: str) -> None:
        """Set the game status.
        
        Args:
            status: New game status
        """
        valid_statuses = ["waiting", "playing", "paused", "ended"]
        if status in valid_statuses:
            self._game_status = status
    
    def get_round_number(self) -> int:
        """Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
    
    def next_round(self) -> None:
        """Advance to the next round."""
        self._round_number += 1
        # Reset health for all tanks at start of new round
        for tank_id in self._health:
            self._health[tank_id] = 100
    
    def _check_game_end(self) -> None:
        """Check if the game should end based on current state."""
        # If max rounds reached, end game
        if self._round_number > self._max_rounds:
            self._game_status = "ended"
            return
            
        # Check if all tanks are destroyed
        all_destroyed = all(health <= 0 for health in self._health.values())
        if all_destroyed:
            self._game_status = "ended"
    
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._scores.clear()
        self._health.clear()
        self._game_status = "waiting"
        self._round_number = 1
    
    def get_leaderboard(self) -> Dict[str, int]:
        """Get the current leaderboard sorted by scores.
        
        Returns:
            Dict[str, int]: Dictionary mapping tank IDs to their scores
        """
        # Sort by score in descending order
        sorted_scores = sorted(self._scores.items(), key=lambda x: x[1], reverse=True)
        return dict(sorted_scores)
    
    @property
    def scores(self) -> Dict[str, int]:
        """Get all scores.
        
        Returns:
            Dict[str, int]: All tank scores
        """
        return self._scores.copy()
    
    @property
    def health(self) -> Dict[str, int]:
        """Get all health values.
        
        Returns:
            Dict[str, int]: All tank health values
        """
        return self._health.copy()
    
    @property
    def round_number(self) -> int:
        """Get the current round number.
        
        Returns:
            int: Current round number
        """
        return self._round_number
    
    @property
    def max_rounds(self) -> int:
        """Get the maximum number of rounds.
        
        Returns:
            int: Maximum number of rounds
        """
        return self._max_rounds