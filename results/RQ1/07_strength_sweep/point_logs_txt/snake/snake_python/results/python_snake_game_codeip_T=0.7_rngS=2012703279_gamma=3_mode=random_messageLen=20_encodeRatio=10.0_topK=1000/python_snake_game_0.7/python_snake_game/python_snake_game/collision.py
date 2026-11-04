"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import List, Tuple
from dataclasses import dataclass

from .snake import Position


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize collision detector with grid dimensions.
        
        Args:
            grid_width: The width of the game grid.
            grid_height: The height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake_head: Position, snake_body: List[Position], 
                       food_position: Position) -> Tuple[bool, bool, bool]:
        """
        Check for collisions between snake and game elements.
        
        Args:
            snake_head: The current head position of the snake.
            snake_body: List of all positions occupied by the snake.
            food_position: The current position of the food.
            
        Returns:
            Tuple[bool, bool, bool]: A tuple containing:
                - True if snake collides with itself
                - True if snake collides with boundary
                - True if snake eats food
        """
        # Check self collision (snake head hitting body)
        self_collision = snake_head in snake_body[1:]
        
        # Check boundary collision
        boundary_collision = (
            snake_head.x < 0 or 
            snake_head.x >= self._grid_width or 
            snake_head.y < 0 or 
            snake_head.y >= self._grid_height
        )
        
        # Check food collision (snake head eating food)
        food_collision = snake_head == food_position
        
        return (self_collision, boundary_collision, food_collision)