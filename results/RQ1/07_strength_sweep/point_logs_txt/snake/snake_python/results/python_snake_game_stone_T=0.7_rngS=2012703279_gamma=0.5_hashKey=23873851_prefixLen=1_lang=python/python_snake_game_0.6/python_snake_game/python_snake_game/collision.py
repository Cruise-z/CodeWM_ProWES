"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and food, as well as snake self-collision.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """Handles collision detection in the game."""
    
    def __init__(self, snake: Snake, food: Food):
        """
        Initialize the collision detector with snake and food objects.
        
        Args:
            snake: The Snake object to check collisions for.
            food: The Food object to check collisions against.
        """
        self._snake = snake
        self._food = food
    
    def check_collision(self) -> bool:
        """
        Check if the snake has collided with the food.
        
        Returns:
            bool: True if collision occurred, False otherwise.
        """
        snake_head = self._snake.head
        food_position = self._food.position
        
        return snake_head == food_position
    
    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            bool: True if self-collision occurred, False otherwise.
        """
        snake_head = self._snake.head
        snake_segments = self._snake.segments
        
        # Check if the head position matches any body segment
        for i, segment in enumerate(snake_segments):
            if i == 0:
                continue  # Skip the head itself
            if segment == snake_head:
                return True
                
        return False