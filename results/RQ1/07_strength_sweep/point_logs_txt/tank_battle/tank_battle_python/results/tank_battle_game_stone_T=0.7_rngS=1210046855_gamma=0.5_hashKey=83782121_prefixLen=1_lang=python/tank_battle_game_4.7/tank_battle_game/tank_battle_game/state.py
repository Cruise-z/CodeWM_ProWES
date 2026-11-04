"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state.
"""

from typing import Dict, Any, List
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the overall game state including tanks, projectiles, and scores."""
    
    def __init__(self) -> None:
        """Initialize the game state with default values."""
        self._tanks: List[Tank] = []
        self._projectiles: List[Projectile] = []
        self._scores: Dict[str, int] = {}
        self._game_over = False
        self._winner = None
        
    def update(self, tanks: List[Tank], projectiles: List[Projectile], 
               collision_detector: Collision) -> None:
        """Update the game state based on current game objects and collisions.
        
        Args:
            tanks: List of active tanks in the game.
            projectiles: List of active projectiles in the game.
            collision_detector: The collision detector to use for checking collisions.
        """
        # Store tanks and projectiles
        self._tanks = tanks
        self._projectiles = projectiles
        
        # Check for collisions
        self._handle_collisions(collision_detector)
        
        # Update scores (simplified example)
        self._update_scores()
        
        # Check game over conditions
        self._check_game_over()
        
    def _handle_collisions(self, collision_detector: Collision) -> None:
        """Handle collisions between projectiles and tanks.
        
        Args:
            collision_detector: The collision detector to use for checking collisions.
        """
        # Detect all collisions
        collisions = collision_detector.detect_multiple(self._projectiles, self._tanks)
        
        # Process each collision
        for proj_idx, tank_idx in collisions:
            if proj_idx < len(self._projectiles) and tank_idx < len(self._tanks):
                # Mark projectile as inactive
                self._projectiles[proj_idx].set_active(False)
                
                # Update score (example: 10 points per hit)
                tank_id = f"tank_{tank_idx}"
                if tank_id not in self._scores:
                    self._scores[tank_id] = 0
                self._scores[tank_id] += 10
                
    def _update_scores(self) -> None:
        """Update scores based on game events."""
        # In a more complex game, this might involve:
        # - Tracking kills
        # - Managing team scores
        # - Handling special events
        pass
        
    def _check_game_over(self) -> None:
        """Check if the game has ended based on win/lose conditions."""
        # Simple example: game ends when no tanks remain
        if len(self._tanks) == 0:
            self._game_over = True
            self._winner = "No one (all tanks destroyed)"
        elif len(self._tanks) == 1:
            # If only one tank remains, it's the winner
            self._game_over = True
            self._winner = f"Tank {self._tanks[0]}"
            
    def get_tanks(self) -> List[Tank]:
        """Get the list of active tanks.
        
        Returns:
            List of Tank objects.
        """
        return self._tanks
        
    def get_projectiles(self) -> List[Projectile]:
        """Get the list of active projectiles.
        
        Returns:
            List of Projectile objects.
        """
        return self._projectiles
        
    def get_scores(self) -> Dict[str, int]:
        """Get the current scores.
        
        Returns:
            Dictionary mapping player identifiers to their scores.
        """
        return self._scores
        
    def is_game_over(self) -> bool:
        """Check if the game has ended.
        
        Returns:
            True if the game is over, False otherwise.
        """
        return self._game_over
        
    def get_winner(self) -> Any:
        """Get the winner of the game.
        
        Returns:
            The winner identifier or None if game is not over.
        """
        return self._winner
        
    def reset(self) -> None:
        """Reset the game state to initial values."""
        self._tanks.clear()
        self._projectiles.clear()
        self._scores.clear()
        self._game_over = False
        self._winner = None