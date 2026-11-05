"""
Snake entity module for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to player input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get the current segments of the snake.
        
        Returns:
            A list of tuples representing the positions of each segment
        """
        return self._segments.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            A tuple representing the x, y coordinates of the head
        """
        return self._segments[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the snake's movement.
        The head moves according to the current direction, and each subsequent
        segment follows the previous one.
        """
        # Update direction from next direction
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. This method adds a new segment
        at the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Args:
            direction: A tuple representing the new direction (dx, dy)
        """
        # Prevent 180-degree turns
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._next_direction = direction

    def check_collision(self, bounds: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with itself or the boundaries.
        
        Args:
            bounds: A tuple representing the game area dimensions (width, height)
            
        Returns:
            True if collision occurred, False otherwise
        """
        # Check boundary collision
        width, height = bounds
        head_x, head_y = self.head
        
        if (head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height):
            return True
            
        # Check self collision (skip head)
        for segment in self._segments[1:]:
            if segment == self.head:
                return True
                
        return False