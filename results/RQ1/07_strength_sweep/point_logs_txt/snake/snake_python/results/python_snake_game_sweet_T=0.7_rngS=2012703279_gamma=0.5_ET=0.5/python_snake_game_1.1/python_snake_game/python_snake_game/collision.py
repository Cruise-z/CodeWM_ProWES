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
        Initialize the collision detector with snake and food references.
        
        Args:
            snake: Snake instance to check collisions against.
            food: Food instance to check collisions against.
        """
        self._snake = snake
        self._food = food
    
    def check_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            bool: True if collision detected, False otherwise.
        """
        # Get the snake's head position
        head = self._snake.head
        
        # Check if head collides with any body segment (excluding the head itself)
        for i, segment in enumerate(self._snake.segments):
            if i == 0:
                continue  # Skip the head segment
            if segment == head:
                return True
                
        return False
    
    def check_food_collision(self) -> bool:
        """
        Check if the snake's head has eaten the food.
        
        Returns:
            bool: True if food eaten, False otherwise.
        """
        return self._snake.head == self._food.position