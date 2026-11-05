"""
Collision detection implementation for the Python Snake Game.

This module contains the Collision class which handles collision checks
between the snake, food, and game boundaries.
"""

from typing import Tuple
import pygame


class Collision:
    """Handles collision detection for the game entities."""

    def __init__(self, screen_size: Tuple[int, int] = (800, 600)) -> None:
        """
        Initialize the collision detector with screen dimensions.

        Args:
            screen_size: The dimensions of the game screen (width, height)
        """
        self._screen_size = screen_size

    def check_wall_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if a position collides with the game boundaries.

        Args:
            position: Position to check (x, y)

        Returns:
            True if collision with wall detected, False otherwise
        """
        x, y = position
        width, height = self._screen_size
        
        return x < 0 or x >= width or y < 0 or y >= height

    def check_snake_collision(self, snake, ignore_tail: bool = False) -> bool:
        """
        Check if the snake's head collides with its own body.

        Args:
            snake: The Snake instance to check
            ignore_tail: If True, don't count the tail segment in collision checks

        Returns:
            True if collision with snake's body detected, False otherwise
        """
        head = snake.head
        return snake.check_collision(head, ignore_tail)

    def check_food_collision(self, snake, food) -> bool:
        """
        Check if the snake's head collides with the food.

        Args:
            snake: The Snake instance
            food: The Food instance

        Returns:
            True if collision with food detected, False otherwise
        """
        return snake.head == food.get_position()

    def check_collision(self, snake, food) -> bool:
        """
        Perform all collision checks: walls, snake body, and food.

        Args:
            snake: The Snake instance
            food: The Food instance

        Returns:
            True if any collision occurred, False otherwise
        """
        # Check wall collision
        if self.check_wall_collision(snake.head):
            return True
        
        # Check snake body collision (ignore tail since we just moved)
        if self.check_snake_collision(snake, ignore_tail=True):
            return True
        
        # Check food collision
        if self.check_food_collision(snake, food):
            return True
        
        return False