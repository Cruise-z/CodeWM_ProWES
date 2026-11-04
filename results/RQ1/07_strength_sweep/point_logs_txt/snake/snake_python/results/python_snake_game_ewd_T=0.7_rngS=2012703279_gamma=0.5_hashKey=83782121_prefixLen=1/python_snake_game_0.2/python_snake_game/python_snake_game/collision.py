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
    Handles collision detection in the Snake game.
    
    This class provides methods to check various types of collisions
    including snake-wall, snake-self, and snake-food collisions.
    """

    def __init__(self, screen_size: Tuple[int, int], 
                 segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_size: The dimensions of the game screen (width, height)
            segment_size: The width and height of each game element
        """
        self.screen_width, self.screen_height = screen_size
        self.segment_size = segment_size
        
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return True
            
        return False
        
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if collision with self occurred, False otherwise
        """
        head = snake.head
        
        # Check if head collides with any body segment
        for segment in snake.segments[1:]:
            if head == segment:
                return True
                
        return False
        
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if collision with food occurred, False otherwise
        """
        return snake.head == food.position