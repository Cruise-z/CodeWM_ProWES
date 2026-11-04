"""
Collision detection module for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the snake game."""
    
    def __init__(self, grid_size: Tuple[int, int] = (20, 20)):
        """
        Initialize the collision detector with grid dimensions.
        
        Args:
            grid_size: The dimensions of the game grid (width, height).
        """
        self._grid_width, self._grid_height = grid_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake: The snake object to check collisions for.
            food: The food object to check collisions against.
            
        Returns:
            String indicating the type of collision:
            - "none" if no collision occurs
            - "self" if snake collides with itself
            - "boundary" if snake collides with game boundary
            - "food" if snake head collides with food
        """
        # Check collision with self
        if snake.check_collision_with_self():
            return "self"
        
        # Get snake head position
        head = snake.get_head()
        
        # Check boundary collision
        head_x, head_y = head
        if (head_x < 0 or head_x >= self._grid_width or 
            head_y < 0 or head_y >= self._grid_height):
            return "boundary"
        
        # Check food collision
        food_pos = food.get_position()
        if head == food_pos:
            return "food"
        
        return "none"