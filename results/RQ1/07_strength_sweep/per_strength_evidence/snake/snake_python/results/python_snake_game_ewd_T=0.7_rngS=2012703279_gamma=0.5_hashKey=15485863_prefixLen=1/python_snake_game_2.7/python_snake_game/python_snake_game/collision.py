"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles all collision
detection logic between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    including snake-wall, snake-self, and snake-food collisions.
    """
    
    @staticmethod
    def check_wall_collision(snake: Snake, screen_width: int, screen_height: int) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= screen_width or 
            head_y < 0 or head_y >= screen_height):
            return True
            
        return False
    
    @staticmethod
    def check_self_collision(snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        # Get the head position
        head = snake.head
        
        # Check if head collides with any body segment
        # Skip the first segment since it's the head itself
        for segment in snake.segments[1:]:
            if head == segment:
                return True
                
        return False
    
    @staticmethod
    def check_food_collision(snake: Snake, food: Food) -> bool:
        """
        Check if the snake has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake.head == food.position