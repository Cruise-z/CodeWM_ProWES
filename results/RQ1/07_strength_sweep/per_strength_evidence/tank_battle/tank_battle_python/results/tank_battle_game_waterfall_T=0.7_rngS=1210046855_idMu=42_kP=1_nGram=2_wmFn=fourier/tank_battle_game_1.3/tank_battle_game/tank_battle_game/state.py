"""
Game state update module for the tank battle game.

This module implements the logic for updating game state based on
game events and interactions between objects.
"""

from typing import List, Tuple
from tank_battle_game.tank import Tank
from tank_battle_game.projectile import Projectile
from tank_battle_game.collision import Collision


class State:
    """Handles game state updates and management."""
    
    def __init__(self) -> None:
        """
        Initialize the state manager.
        
        Sets up default parameters for game state management.
        """
        self.score = 0
        self.game_over = False
        self.winner = None
    
    def update_tank_position(self, tank: Tank, dx: float, dy: float) -> None:
        """
        Update the position of a tank.
        
        Args:
            tank (Tank): The tank whose position needs to be updated
            dx (float): Change in x coordinate
            dy (float): Change in y coordinate
        """
        tank.x += dx
        tank.y += dy
    
    def update_projectile_position(self, projectile: Projectile, dx: float, dy: float) -> None:
        """
        Update the position of a projectile.
        
        Args:
            projectile (Projectile): The projectile whose position needs to be updated
            dx (float): Change in x coordinate
            dy (float): Change in y coordinate
        """
        projectile.x += dx
        projectile.y += dy
    
    def remove_inactive_projectiles(self, projectiles: List[Projectile]) -> List[Projectile]:
        """
        Remove inactive projectiles from the list.
        
        Args:
            projectiles (List[Projectile]): List of projectiles to filter
            
        Returns:
            List[Projectile]: Filtered list containing only active projectiles
        """
        return [p for p in projectiles if p.active]
    
    def handle_collisions(self, tank: Tank, projectiles: List[Projectile], 
                         collision_detector: Collision) -> List[int]:
        """
        Handle collisions between tank and projectiles.
        
        Args:
            tank (Tank): The tank to check collisions for
            projectiles (List[Projectile]): List of projectiles to check
            collision_detector (Collision): Collision detection instance
            
        Returns:
            List[int]: List of indices of projectiles that collided with the tank
        """
        # Detect collisions
        collided_indices = collision_detector.detect(tank, projectiles)
        
        # Update score based on collisions
        self.score += len(collided_indices)
        
        # Mark collided projectiles as inactive
        for index in collided_indices:
            if index < len(projectiles):
                projectiles[index].active = False
        
        return collided_indices
    
    def check_game_over(self, tank: Tank, projectiles: List[Projectile], 
                       collision_detector: Collision) -> bool:
        """
        Check if the game should end based on current state.
        
        Args:
            tank (Tank): The tank to check conditions for
            projectiles (List[Projectile]): List of projectiles to check
            collision_detector (Collision): Collision detection instance
            
        Returns:
            bool: True if game is over, False otherwise
        """
        # Check if any projectile has hit the boundary
        for projectile in projectiles:
            if collision_detector.detect_projectile_boundary(projectile):
                self.game_over = True
                self.winner = "Tank"  # For now, assume tank wins if projectile hits boundary
                break
        
        return self.game_over
    
    def update(self, tank: Tank, projectiles: List[Projectile], 
              collision_detector: Collision) -> None:
        """
        Update the game state based on current game objects and events.
        
        Args:
            tank (Tank): The main tank in the game
            projectiles (List[Projectile]): List of active projectiles
            collision_detector (Collision): Collision detection instance
        """
        # Remove inactive projectiles
        projectiles[:] = self.remove_inactive_projectiles(projectiles)
        
        # Handle collisions
        self.handle_collisions(tank, projectiles, collision_detector)
        
        # Check if game is over
        self.check_game_over(tank, projectiles, collision_detector)