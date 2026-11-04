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

    def __init__(self, screen_width: int = 800, screen_height: int = 600, 
                 grid_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            grid_size: The size of each grid cell in pixels
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.grid_size = grid_size

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with any wall.
        
        Args:
            snake: The Snake instance to check
            
        Returns:
            True if collision with wall occurred, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the game boundaries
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
        # Get the head position
        head = snake.head
        
        # Check if head collides with any body segment
        for i, segment in enumerate(snake.segments):
            if i == 0:  # Skip head
                continue
            if head == segment:
                return True
                
        return False

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The Snake instance to check
            food: The Food instance to check
            
        Returns:
            True if snake head collides with food, False otherwise
        """
        snake_head_rect = pygame.Rect(
            snake.head[0], 
            snake.head[1], 
            self.grid_size, 
            self.grid_size
        )
        
        food_rect = food.get_rect()
        
        return snake_head_rect.colliderect(food_rect)