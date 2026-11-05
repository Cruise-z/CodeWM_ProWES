"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic including snake-wall collisions and snake-self collisions.
"""

from typing import Tuple, List
import pygame


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay such as wall collisions and self-collisions.
    """
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size
    
    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: List[Tuple[int, int]]) -> bool:
        """
        Check if the snake has collided with itself or the walls.
        
        Args:
            snake_head: The position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            
        Returns:
            True if collision occurred, False otherwise
        """
        head_x, head_y = snake_head
        
        # Check wall collisions
        if (head_x < 0 or head_x >= self._grid_size[0] or 
            head_y < 0 or head_y >= self._grid_size[1]):
            return True
        
        # Check self collision (skip the head in the comparison)
        for i, segment in enumerate(snake_segments):
            if i == 0:
                continue  # Skip head
            if segment == snake_head:
                return True
                
        return False