"""
Game state management module for the tank battle game.

This module implements the logic for updating and managing the game state
during gameplay.
"""

from typing import Dict, Any
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Manages the overall game state including tanks, projectiles, and scores."""
    
    def __init__(self) -> None:
        """
        Initialize the game state manager.
        
        Sets up default game state values including scores and active entities.
        """
        self.score = 0
        self.game_over = False
        self.winner = None
        self.tanks: Dict[str, Tank] = {}
        self.projectiles: Dict[str, Projectile] = {}
        self.collision_detector = Collision()
    
    def update(self, tanks: Dict[str, Tank], 
               projectiles: Dict[str, Projectile],
               boundary_width: float = 800.0,
               boundary_height: float = 600.0) -> None:
        """
        Update the game state based on current game entities.
        
        Args:
            tanks (Dict[str, Tank]): Dictionary of active tanks
            projectiles (Dict[str, Projectile]): Dictionary of active projectiles
            boundary_width (float): Width of the game boundary
            boundary_height (float): Height of the game boundary
        """
        # Update all tanks
        for tank in tanks.values():
            tank.update()
        
        # Update all projectiles
        for projectile in projectiles.values():
            projectile.update()
        
        # Check for collisions between projectiles and tanks
        for proj_id, projectile in list(projectiles.items()):
            if not projectile.active:
                continue
                
            for tank_id, tank in tanks.items():
                if self.collision_detector.detect_tank_projectile_collision(tank, projectile):
                    # Handle hit - remove projectile and increase score
                    projectile.deactivate()
                    self.score += 10
                    break
        
        # Check for boundary collisions
        for proj_id, projectile in list(projectiles.items()):
            if not projectile.active:
                continue
                
            if self.collision_detector.detect_projectile_boundary_collision(
                projectile, boundary_width, boundary_height
            ):
                # Remove projectile when it hits boundary
                projectile.deactivate()
        
        # Check if game should end (example condition)
        if len(tanks) <= 1:
            self.game_over = True
            if tanks:
                self.winner = next(iter(tanks.keys()))