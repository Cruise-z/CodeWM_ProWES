"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple, List
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the Snake game."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_width, self._grid_height = grid_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between the snake, food, and boundaries.
        
        Args:
            snake: The Snake instance to check collisions for.
            food: The Food instance to check collisions against.
            
        Returns:
            A string indicating the type of collision:
            - "none": No collision occurred
            - "self": Snake collided with itself
            - "boundary": Snake hit the boundary
            - "food": Snake ate the food
        """
        # Check if snake has collided with itself
        if snake.check_collision_with_self():
            return "self"
        
        # Get snake head position
        head_position = snake.get_head_position()
        head_x, head_y = head_position
        
        # Check if snake hit the boundary
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "boundary"
        
        # Check if snake ate the food
        food_position = food.get_position()
        if head_position == food_position:
            return "food"
        
        # No collision occurred
        return "none"