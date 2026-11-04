"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles the detection
of collisions between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check for various types of collisions
    such as snake-food collision and snake-boundary collision.
    """
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position
    
    @staticmethod
    def check_boundary_collision(snake: Snake, grid_width: int, grid_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            grid_width: The width of the game grid in pixels
            grid_height: The height of the game grid in pixels
            
        Returns:
            True if the snake's head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the boundaries
        if head_x < 0 or head_x >= grid_width or head_y < 0 or head_y >= grid_height:
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments, False otherwise
        """
        snake_head = snake.get_head_position()
        segments = snake.get_all_segments()
        
        # Check if head position matches any body segment (excluding the head itself)
        for i, segment in enumerate(segments):
            if i == 0:
                continue  # Skip the head
            if segment == snake_head:
                return True
                
        return False