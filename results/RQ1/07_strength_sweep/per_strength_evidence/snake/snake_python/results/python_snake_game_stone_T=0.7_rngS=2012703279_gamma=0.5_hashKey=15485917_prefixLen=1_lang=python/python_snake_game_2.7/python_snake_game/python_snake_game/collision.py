"""
Collision detection module for the Python Snake Game.

This module defines the Collision class which handles collision
detection between the snake and food, as well as snake self-collision.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """Handles collision detection in the game."""
    
    @staticmethod
    def check_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        return snake.head == food.position
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check self-collision for
            
        Returns:
            True if snake head collides with any of its body segments,
            False otherwise
        """
        # Get the snake's head position
        head = snake.head
        
        # Check if head collides with any body segment (excluding the head itself)
        for segment in snake.segments[1:]:
            if head == segment:
                return True
        
        return False