"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-food collisions
    and snake-boundary collisions.
    """
    
    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_snake_boundary_collision(snake: Snake, 
                                     grid_width: int, 
                                     grid_height: int,
                                     segment_size: int) -> bool:
        """
        Check if the snake has collided with the game boundary.
        
        Args:
            snake: The Snake instance to check collision for
            grid_width: The width of the game grid in segments
            grid_height: The height of the game grid in segments
            segment_size: The size of each grid segment in pixels
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the grid boundaries
        if (head_x < 0 or head_x >= grid_width * segment_size or
            head_y < 0 or head_y >= grid_height * segment_size):
            return True
            
        return False
    
    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        return snake.collides_with_self()