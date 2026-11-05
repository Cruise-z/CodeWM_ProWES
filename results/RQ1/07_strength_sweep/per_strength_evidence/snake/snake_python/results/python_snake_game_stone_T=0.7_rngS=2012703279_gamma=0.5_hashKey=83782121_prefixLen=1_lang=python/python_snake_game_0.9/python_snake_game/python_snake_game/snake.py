"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import Tuple, List
import pygame


class Snake:
    """
    Represents the snake in the Snake game.
    
    The snake is composed of multiple segments and can move in four directions.
    It grows when it eats food and can collide with itself or the game boundaries.
    """

    def __init__(self, initial_position: Tuple[int, int] = (100, 100), 
                 segment_size: int = 20) -> None:
        """
        Initialize the Snake with an initial position and segment size.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The width and height of each snake segment
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction = (1, 0)  # Start moving right
        self.grow_pending = False

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The x, y coordinates of the snake's head
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            List of (x, y) coordinates for each segment
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the previous segment's
        position, with the head moving according to the current direction.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Shift all segments
        self._segments = [new_head] + self._segments[:-1]

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        """
        if not self._segments:
            return
            
        # Add new segment at the tail position
        tail = self._segments[-1]
        self._segments.append(tail)

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake movement.
        
        Prevents 180-degree turns (can't reverse into itself).
        
        Args:
            new_direction: New movement direction as (dx, dy) tuple
        """
        # Prevent 180-degree turn
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction

    def collides_with_self(self) -> bool:
        """
        Check if the snake's head collides with any of its body segments.
        
        Returns:
            True if head collides with any segment, False otherwise
        """
        if len(self._segments) < 2:
            return False
            
        head = self.head
        # Check if head collides with any body segment (excluding head itself)
        for segment in self._segments[1:]:
            if segment == head:
                return True
        return False

    def get_rect(self) -> pygame.Rect:
        """
        Get a pygame.Rect representing the snake's head.
        
        Returns:
            A Rect object representing the snake's head
        """
        head_x, head_y = self.head
        return pygame.Rect(head_x, head_y, self.segment_size, self.segment_size)