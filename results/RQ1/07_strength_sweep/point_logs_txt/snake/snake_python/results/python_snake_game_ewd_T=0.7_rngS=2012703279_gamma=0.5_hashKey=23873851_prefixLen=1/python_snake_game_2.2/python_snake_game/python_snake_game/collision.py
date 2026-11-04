"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake and various game elements like food, walls, and itself.
"""

from typing import Tuple, List
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection for the Snake game.
    
    This class provides methods to check if collisions occur between
    the snake and food, walls, or the snake's own body.
    """

    @staticmethod
    def check_collision(snake: Snake, food: Food, grid_width: int, 
                       grid_height: int) -> bool:
        """
        Check if the snake has collided with anything.
        
        A collision occurs when the snake's head hits the wall, itself,
        or when it eats food (which is handled separately).
        
        Args:
            snake: The snake object to check for collisions.
            food: The food object to check for collision.
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
            
        Returns:
            True if a collision occurred, False otherwise.
        """
        # Get snake head position
        head = snake.head
        
        # Check wall collision
        if (head[0] < 0 or head[0] >= grid_width or 
            head[1] < 0 or head[1] >= grid_height):
            return True
        
        # Check self collision (skip the head when checking body segments)
        body_segments = snake.body
        if len(body_segments) > 1:
            for segment in body_segments[1:]:
                if head == segment:
                    return True
        
        # No collision detected
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check for food collision.
            food: The food object to check for collision.
            
        Returns:
            True if the snake head collides with food, False otherwise.
        """
        return snake.head == food.position