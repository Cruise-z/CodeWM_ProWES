"""
Collision detection implementation for the Python Snake Game.

This module defines the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame
from python_snake_game.snake import Snake
from python_snake_game.food import Food


class Collision:
    """
    Handles collision detection in the Snake Game.
    
    This class provides methods to check various types of collisions
    that can occur during gameplay.
    """
    
    def __init__(self, screen_width: int, screen_height: int, segment_size: int = 20) -> None:
        """
        Initialize a new Collision instance.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each grid segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
        
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The Snake instance to check collision for
            food: The Food instance to check collision with
            
        Returns:
            True if the snake's head collides with the food, False otherwise
        """
        # Get the snake's head position
        head = snake.head
        
        # Get the food's rectangle representation
        food_rect = food.get_rect()
        
        # Create a rectangle for the snake's head
        head_rect = pygame.Rect(head[0], head[1], self.segment_size, self.segment_size)
        
        # Check if the rectangles intersect
        return head_rect.colliderect(food_rect)
        
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head is outside the game boundaries, False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the screen boundaries
        return (head_x < 0 or head_x >= self.screen_width or 
                head_y < 0 or head_y >= self.screen_height)
                
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The Snake instance to check collision for
            
        Returns:
            True if the snake's head collides with any of its body segments, False otherwise
        """
        return snake.check_collision_with_self()