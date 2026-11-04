"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> dict:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions with.
            
        Returns:
            Dictionary containing collision status information:
            - head_collision: bool, True if snake head collides with itself
            - boundary_collision: bool, True if snake head hits grid boundary
            - food_collision: bool, True if snake head eats food
        """
        # Get snake head position
        head = snake.head
        
        # Check if snake head collides with itself (body collision)
        head_collision = head in snake.segments[1:]
        
        # Check if snake head hits boundary
        boundary_collision = (
            head[0] < 0 or 
            head[0] >= self._grid_width or 
            head[1] < 0 or 
            head[1] >= self._grid_height
        )
        
        # Check if snake head eats food
        food_collision = head == food.position
        
        return {
            "head_collision": head_collision,
            "boundary_collision": boundary_collision,
            "food_collision": food_collision
        }