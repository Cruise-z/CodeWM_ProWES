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
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 segment_size: int = 20) -> None:
        """
        Initialize the Collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            True if the snake's head has hit a wall, False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        return snake.check_collision_with_self()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for collisions
            food: The Food object to check for collisions
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        if food.is_consumed():
            return False
            
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position