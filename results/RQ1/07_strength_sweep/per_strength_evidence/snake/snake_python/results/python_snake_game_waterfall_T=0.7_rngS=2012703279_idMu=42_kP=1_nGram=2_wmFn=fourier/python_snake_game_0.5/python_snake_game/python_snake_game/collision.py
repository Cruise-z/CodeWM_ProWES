"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake game.
    
    This class provides methods to check for collisions between the snake
    and food, as well as between the snake and itself.
    """
    
    @staticmethod
    def check_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake object to check collision for
            food: The Food object to check collision against
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.get_position()
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake object to check for self-collision
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        # Get the position of the snake's head
        head = snake.head
        
        # Check if the head position matches any body segment (excluding the head itself)
        segments = snake.get_segments()
        for i, segment in enumerate(segments):
            if i == 0:  # Skip the head
                continue
            if head == segment:
                return True
                
        return False