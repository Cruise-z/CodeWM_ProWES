"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food collection, and boundary collisions.
    """

    def __init__(self, grid_size: Tuple[int, int] = (20, 20)) -> None:
        """
        Initialize the Collision handler with grid size.
        
        Args:
            grid_size: The dimensions of the game grid (width, height)
        """
        self._grid_size = grid_size

    def check_collision(self, snake_head: Tuple[int, int], 
                       snake_segments: list, 
                       food_position: Tuple[int, int],
                       boundary_collision: bool = True) -> str:
        """
        Check for various types of collisions.
        
        Args:
            snake_head: Position of the snake's head (x, y)
            snake_segments: List of all snake segment positions
            food_position: Position of the food (x, y)
            boundary_collision: Whether to check for boundary collisions
            
        Returns:
            A string indicating the type of collision:
            - "none" if no collision occurs
            - "self" if snake collides with itself
            - "boundary" if snake hits the game boundary
            - "food" if snake eats the food
        """
        # Check if snake collides with itself
        if snake_head in snake_segments[1:]:
            return "self"
        
        # Check boundary collision
        if boundary_collision:
            head_x, head_y = snake_head
            grid_width, grid_height = self._grid_size
            
            if (head_x < 0 or head_x >= grid_width or 
                head_y < 0 or head_y >= grid_height):
                return "boundary"
        
        # Check if snake ate the food
        if snake_head == food_position:
            return "food"
        
        return "none"