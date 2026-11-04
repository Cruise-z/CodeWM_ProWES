"""
Collision detection module for the Python Snake Game.

This module implements the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    Provides methods to check if the snake has collided with food or itself.
    """

    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.get_position()

    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object
            
        Returns:
            True if snake head collides with any body segment, False otherwise
        """
        # Get all segments except the head
        body_segments = snake.get_segments()[1:]
        
        # Check if head position matches any body segment
        return snake.head in body_segments