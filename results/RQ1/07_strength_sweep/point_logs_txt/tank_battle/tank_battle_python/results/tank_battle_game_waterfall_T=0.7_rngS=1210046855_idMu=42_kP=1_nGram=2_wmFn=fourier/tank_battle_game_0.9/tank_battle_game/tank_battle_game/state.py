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
               boundary_width: float,
               boundary_height: float) -> None:
        """
        Update the game state based on current entities and boundaries.
        
        Args:
            tanks (Dict[str, Tank]): Dictionary of active tanks
            projectiles (Dict[str, Projectile]): Dictionary of active projectiles
            boundary_width (float): Width of the game boundary
            boundary_height (float): Height of the game boundary
        """
        # Update all tanks
        for tank_id, tank in tanks.items():
            tank.update()
        
        # Update all projectiles
        for proj_id, projectile in projectiles.items():
            projectile.update()
        
        # Check for collisions between projectiles and tanks
        self._check_projectile_tank_collisions(tanks, projectiles)
        
        # Check for boundary collisions
        self._check_boundary_collisions(projectiles, boundary_width, boundary_height)
        
        # Remove inactive projectiles
        self._cleanup_inactive_projectiles(projectiles)
    
    def _check_projectile_tank_collisions(self, tanks: Dict[str, Tank], 
                                        projectiles: Dict[str, Projectile]) -> None:
        """
        Check for collisions between projectiles and tanks.
        
        Args:
            tanks (Dict[str, Tank]): Dictionary of active tanks
            projectiles (Dict[str, Projectile]): Dictionary of active projectiles
        """
        for proj_id, projectile in list(projectiles.items()):
            if not projectile.active:
                continue
                
            for tank_id, tank in tanks.items():
                if self.collision_detector.detect_tank_projectile_collision(tank, projectile):
                    # Handle hit - remove projectile and increase score
                    projectile.deactivate()
                    self.score += 10
    
    def _check_boundary_collisions(self, projectiles: Dict[str, Projectile],
                                 boundary_width: float,
                                 boundary_height: float) -> None:
        """
        Check for collisions between projectiles and game boundaries.
        
        Args:
            projectiles (Dict[str, Projectile]): Dictionary of active projectiles
            boundary_width (float): Width of the game boundary
            boundary_height (float): Height of the game boundary
        """
        for proj_id, projectile in projectiles.items():
            if not projectile.active:
                continue
                
            if self.collision_detector.detect_projectile_boundary_collision(
                projectile, boundary_width, boundary_height
            ):
                projectile.deactivate()
    
    def _cleanup_inactive_projectiles(self, projectiles: Dict[str, Projectile]) -> None:
        """
        Remove inactive projectiles from the dictionary.
        
        Args:
            projectiles (Dict[str, Projectile]): Dictionary of active projectiles
        """
        inactive_proj_ids = [proj_id for proj_id, proj in projectiles.items() 
                           if not proj.active]
        for proj_id in inactive_proj_ids:
            del projectiles[proj_id]
    
    def add_tank(self, tank_id: str, tank: Tank) -> None:
        """
        Add a tank to the game state.
        
        Args:
            tank_id (str): Unique identifier for the tank
            tank (Tank): Tank instance to add
        """
        self.tanks[tank_id] = tank
    
    def remove_tank(self, tank_id: str) -> None:
        """
        Remove a tank from the game state.
        
        Args:
            tank_id (str): Unique identifier for the tank to remove
        """
        if tank_id in self.tanks:
            del self.tanks[tank_id]
    
    def add_projectile(self, proj_id: str, projectile: Projectile) -> None:
        """
        Add a projectile to the game state.
        
        Args:
            proj_id (str): Unique identifier for the projectile
            projectile (Projectile): Projectile instance to add
        """
        self.projectiles[proj_id] = projectile
    
    def remove_projectile(self, proj_id: str) -> None:
        """
        Remove a projectile from the game state.
        
        Args:
            proj_id (str): Unique identifier for the projectile to remove
        """
        if proj_id in self.projectiles:
            del self.projectiles[proj_id]
    
    def get_state(self) -> Dict[str, Any]:
        """
        Get the current game state as a dictionary.
        
        Returns:
            Dict[str, Any]: Current game state information
        """
        return {
            "score": self.score,
            "game_over": self.game_over,
            "winner": self.winner,
            "tanks": len(self.tanks),
            "projectiles": len(self.projectiles)
        }