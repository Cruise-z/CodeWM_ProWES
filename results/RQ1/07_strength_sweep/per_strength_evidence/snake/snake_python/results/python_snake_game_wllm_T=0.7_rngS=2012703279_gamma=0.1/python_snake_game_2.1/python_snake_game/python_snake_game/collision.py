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
    Handles collision detection in the snake game.
    
    This class provides methods to check various types of collisions
    including snake-wall collisions, snake-self collisions, and snake-food collisions.
    """
    
    def __init__(self, screen_width: int, screen_height: int, 
                 segment_size: int = 20) -> None:
        """
        Initialize the collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each snake segment and grid cell
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check for wall collision
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        
        # Check if head is outside the screen boundaries
        if (head_x < 0 or head_x >= self.screen_width or 
            head_y < 0 or head_y >= self.screen_height):
            return True
        return False
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check for self collision
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        return snake.check_self_collision()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check for food collision
            food: The food object to check for collision
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return food.check_eaten(snake.head)
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collision types.
        
        This method combines wall collision, self collision, and food collision
        checks to determine if the game should end or if the snake should grow.
        
        Args:
            snake: The snake object to check for collisions
            food: The food object to check for collisions
            
        Returns:
            True if any collision occurred (wall, self, or food),
            False otherwise
        """
        # Check for wall collision
        if self.check_wall_collision(snake):
            return True
            
        # Check for self collision
        if self.check_self_collision(snake):
            return True
            
        # Check for food collision
        if self.check_food_collision(snake, food):
            return True
            
        return False