"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check various types of collisions
    including snake-food, snake-boundary, and snake-self collisions.
    """

    @staticmethod
    def check_snake_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake instance to check
            food: The food instance to check
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return snake.head == food.position

    @staticmethod
    def check_snake_boundary_collision(snake: Snake, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake instance to check
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= screen_width or 
                head_y < 0 or head_y >= screen_height)

    @staticmethod
    def check_snake_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake instance to check
            
        Returns:
            True if the snake's head has collided with any of its body segments,
            False otherwise
        """
        return snake.check_collision_with_self()