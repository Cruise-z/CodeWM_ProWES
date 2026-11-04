"""
Collision detection implementation for the Snake Game.

This module defines the Collision class which handles checking
for collisions between the snake, food, and game boundaries.
"""

from typing import Tuple
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay, such as snake-self collisions,
    food consumption, and boundary violations.
    """
    
    @staticmethod
    def check_collision_with_self(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for collisions
            
        Returns:
            True if the snake's head has hit any of its body segments,
            False otherwise
        """
        return snake.check_collision_with_self()
    
    @staticmethod
    def check_collision_with_boundary(snake: Snake, 
                                    screen_width: int, 
                                    screen_height: int,
                                    segment_size: int = 20) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake object to check for boundary collisions
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.get_head_position()
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check for food collision
            food: The Food object to check against
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        if food.is_consumed():
            return False
            
        snake_head = snake.get_head_position()
        food_position = food.get_position()
        
        return snake_head == food_position