"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game grid parameters.
        
        Args:
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for collisions between snake, food, and boundaries.
        
        Args:
            snake: The Snake object to check collisions for
            food: The Food object to check collisions with
            
        Returns:
            A string indicating the type of collision:
            - "none" if no collision occurred
            - "food" if snake ate the food
            - "boundary" if snake hit the boundary
            - "self" if snake collided with itself
        """
        # Check collision with food
        if self._check_food_collision(snake, food):
            return "food"
        
        # Check collision with boundaries
        if self._check_boundary_collision(snake):
            return "boundary"
        
        # Check collision with self
        if snake.check_collision_with_self():
            return "self"
        
        return "none"
    
    def _check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake head has eaten the food.
        
        Args:
            snake: The Snake object
            food: The Food object
            
        Returns:
            True if snake head is at the same position as food, False otherwise
        """
        head_position = snake.get_head_position()
        food_position = food.get_position()
        return head_position == food_position
    
    def _check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake head has hit the game boundary.
        
        Args:
            snake: The Snake object
            
        Returns:
            True if snake head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= self.grid_width * self.segment_size or
            head_y < 0 or head_y >= self.grid_height * self.segment_size):
            return True
            
        return False