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
    including snake-self collision, food collision, and boundary collision.
    """
    
    def __init__(self, screen_width: int = 800, screen_height: int = 600,
                 segment_size: int = 20) -> None:
        """
        Initialize the collision detector with game dimensions.
        
        Args:
            screen_width: The width of the game screen in pixels
            screen_height: The height of the game screen in pixels
            segment_size: The width and height of each snake segment
        """
        self.screen_width = screen_width
        self.screen_height = screen_height
        self.segment_size = segment_size
    
    def check_collision(self, snake: Snake, food: Food) -> str:
        """
        Check for all types of collisions and return the type of collision.
        
        Args:
            snake: The snake object to check collisions for
            food: The food object to check collisions with
            
        Returns:
            A string indicating the type of collision:
            - "NONE" if no collision occurred
            - "SELF" if snake collided with itself
            - "BOUNDARY" if snake collided with screen boundaries
            - "FOOD" if snake ate food
        """
        # Check if snake collided with itself
        if snake.check_self_collision():
            return "SELF"
        
        # Check if snake collided with screen boundaries
        head_x, head_y = snake.head
        if (head_x < 0 or head_x >= self.screen_width or
            head_y < 0 or head_y >= self.screen_height):
            return "BOUNDARY"
        
        # Check if snake ate food
        if food.check_eaten(snake.head):
            return "FOOD"
        
        return "NONE"
    
    def check_boundary_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the game boundaries.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake's head is outside the game boundaries,
            False otherwise
        """
        head_x, head_y = snake.head
        return (head_x < 0 or head_x >= self.screen_width or
                head_y < 0 or head_y >= self.screen_height)
    
    def check_self_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with itself.
        
        Args:
            snake: The snake object to check
            
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        return snake.check_self_collision()
    
    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake has eaten the food.
        
        Args:
            snake: The snake object to check
            food: The food object to check
            
        Returns:
            True if the snake's head is at the same position as the food,
            False otherwise
        """
        return food.check_eaten(snake.head)