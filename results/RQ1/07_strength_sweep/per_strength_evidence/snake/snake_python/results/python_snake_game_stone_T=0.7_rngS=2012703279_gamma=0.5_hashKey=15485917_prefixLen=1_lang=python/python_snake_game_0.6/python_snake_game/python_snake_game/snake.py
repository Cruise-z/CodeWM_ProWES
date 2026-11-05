"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to player input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of (x, y) coordinates representing each segment
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the snake's direction.
        The head moves according to the current direction, and each subsequent
        segment follows the previous one.
        """
        # Update direction to next direction if set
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
        
        The new segment is added at the current tail position, effectively
        increasing the snake's length by one segment.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake's movement.
        
        Prevents the snake from reversing into itself by checking that
        the new direction is not opposite to the current direction.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy
                          are -1, 0, or 1 representing movement in x and y directions
        """
        # Prevent reversing into itself
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction

    def check_collision(self, boundaries: Tuple[int, int]) -> bool:
        """
        Check if the snake has collided with the boundaries.
        
        Args:
            boundaries: The width and height of the game area as (width, height)
            
        Returns:
            True if the snake has collided with the boundaries, False otherwise
        """
        width, height = boundaries
        head_x, head_y = self.head
        
        # Check if head is outside the boundaries
        if (head_x < 0 or head_x >= width or 
            head_y < 0 or head_y >= height):
            return True
            
        return False

    def check_self_collision(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake has collided with itself, False otherwise
        """
        # Check if head collides with any other segment
        head = self.head
        for segment in self._segments[1:]:
            if head == segment:
                return True
                
        return False