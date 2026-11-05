"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int, grid_height: int):
        """
        Initialize the collision detector with game grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions in the game.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions against.
            
        Returns:
            String indicating the type of collision:
            - "none": No collision occurred
            - "wall": Snake hit the wall
            - "self": Snake collided with itself
            - "food": Snake ate food
        """
        # Get snake head position
        head_pos = snake.get_head_position()
        
        # Check wall collision
        if (head_pos[0] < 0 or head_pos[0] >= self.grid_width or
            head_pos[1] < 0 or head_pos[1] >= self.grid_height):
            return "wall"
        
        # Check self collision
        if snake.check_collision_with_self():
            return "self"
        
        # Check food collision
        if head_pos == food.get_position():
            return "food"
        
        # No collision
        return "none"