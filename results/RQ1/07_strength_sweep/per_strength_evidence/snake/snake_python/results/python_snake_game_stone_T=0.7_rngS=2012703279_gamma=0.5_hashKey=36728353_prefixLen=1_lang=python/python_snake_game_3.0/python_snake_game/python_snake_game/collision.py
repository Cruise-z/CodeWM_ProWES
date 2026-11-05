"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles various collision
scenarios including snake-wall, snake-self, and snake-food collisions.
"""

from typing import Tuple
import pygame
from .snake import Snake
from .food import Food


class Collision:
    """
    Handles collision detection in the game.
    
    This class provides methods to check for various types of collisions
    that can occur during gameplay, such as wall collisions, self-collisions,
    and food collisions.
    """

    def __init__(self, screen_width: int = 800, screen_height: int = 600) -> None:
        """
        Initialize the collision detector with screen dimensions.
        
        Args:
            screen_width: The width of the game screen
            screen_height: The height of the game screen
        """
        self.screen_width = screen_width
        self.screen_height = screen_height

    def check_wall_collision(self, snake: Snake) -> bool:
        """
        Check if the snake has collided with the screen boundaries.
        
        Args:
            snake: The snake object to check for collisions
            
        Returns:
            True if the snake's head is outside the screen boundaries, False otherwise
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
            snake: The snake object to check for collisions
            
        Returns:
            True if the snake's head collides with any of its segments, False otherwise
        """
        return snake.check_self_collision()

    def check_food_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check if the snake's head has collided with the food.
        
        Args:
            snake: The snake object to check for collisions
            food: The food object to check for collisions
            
        Returns:
            True if the snake's head is at the same position as the food, False otherwise
        """
        head_x, head_y = snake.head
        food_x, food_y = food.position
        
        return (head_x == food_x and head_y == food_y)

    def check_collision(self, snake: Snake, food: Food) -> bool:
        """
        Check all possible collision types.
        
        Args:
            snake: The snake object to check for collisions
            food: The food object to check for collisions
            
        Returns:
            True if any collision occurred, False otherwise
        """
        return (self.check_wall_collision(snake) or 
                self.check_self_collision(snake) or 
                self.check_food_collision(snake, food))