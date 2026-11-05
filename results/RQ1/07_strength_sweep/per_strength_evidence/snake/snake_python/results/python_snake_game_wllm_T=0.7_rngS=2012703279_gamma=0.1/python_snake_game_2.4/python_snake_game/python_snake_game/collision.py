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
    
    This class provides methods to check collisions between the snake,
    food, and game boundaries.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake's head hits a wall, False otherwise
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
            snake: The snake object to check
            
        Returns:
            True if the snake collides with itself, False otherwise
        """
        return snake.check_self_collision()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object
            food: The food object
            
        Returns:
            True if the snake's head touches the food, False otherwise
        """
        snake_head = snake.head
        food_rect = food.get_rect()
        
        # Create a rect for the snake's head
        head_rect = pygame.Rect(snake_head[0], snake_head[1], 
                               self.segment_size, self.segment_size)
        
        # Check if the rectangles intersect
        return head_rect.colliderect(food_rect)
    
    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collisions (walls, self, food).
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if any collision occurs, False otherwise
        """
        return (self.check_wall_collision(snake) or 
                self.check_self_collision(snake) or 
                self.check_food_collision(snake, food))