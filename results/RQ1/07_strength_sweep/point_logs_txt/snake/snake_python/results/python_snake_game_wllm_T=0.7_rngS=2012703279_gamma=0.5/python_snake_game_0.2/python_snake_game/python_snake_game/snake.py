"""
Snake entity implementation for the Python Snake Game.

This module defines the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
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
        self._next_direction: Tuple[int, int] = self._direction

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            The (x, y) coordinates of the snake's head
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
        The head moves according to the direction, and each subsequent segment
        follows the previous one.
        """
        # Update direction to next direction
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless snake is growing)
        self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. The new segment is added at
        the position of the current tail segment.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents the snake from reversing into itself.
        
        Args:
            new_direction: The new direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns (can't go opposite to current direction)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction

    def collides_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        A collision occurs when the snake's head occupies the same position
        as any of its body segments.
        
        Returns:
            True if the snake collides with itself, False otherwise
        """
        head = self.head
        # Check if head position matches any segment position (excluding head itself)
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False

    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect representing the snake's bounding box.
        
        Returns:
            A pygame.Rect object representing the snake's area
        """
        if not self._segments:
            return pygame.Rect(0, 0, 0, 0)
            
        # Get min/max coordinates for all segments
        min_x = min(segment[0] for segment in self._segments)
        max_x = max(segment[0] for segment in self._segments)
        min_y = min(segment[1] for segment in self._segments)
        max_y = max(segment[1] for segment in self._segments)
        
        # Return rectangle covering all segments
        return pygame.Rect(min_x, min_y, 
                          max_x - min_x + self._segment_size,
                          max_y - min_y + self._segment_size)