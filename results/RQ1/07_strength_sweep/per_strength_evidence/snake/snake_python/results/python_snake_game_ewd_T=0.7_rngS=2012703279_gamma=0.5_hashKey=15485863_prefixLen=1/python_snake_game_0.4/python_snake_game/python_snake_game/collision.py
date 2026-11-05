"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, including wall collisions,
    self-collision, and food consumption.
    """
    
    def __init__(self, grid_width: int, grid_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision handler with game grid parameters.
        
        Args:
            grid_width: Width of the game grid in segments
            grid_height: Height of the game grid in segments
            segment_size: Size of each grid segment in pixels
        """
        self.grid_width = grid_width
        self.grid_height = grid_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if the snake has hit a wall, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the grid boundaries
        return (head_x < 0 or head_x >= self.grid_width * self.segment_size or
                head_y < 0 or head_y >= self.grid_height * self.segment_size)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check
            food: The Food object to check
            
        Returns:
            True if the snake has eaten the food, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        food_x, food_y = food.get_position()
        
        # Simple pixel-perfect collision detection
        return head_x == food_x and head_y == food_y