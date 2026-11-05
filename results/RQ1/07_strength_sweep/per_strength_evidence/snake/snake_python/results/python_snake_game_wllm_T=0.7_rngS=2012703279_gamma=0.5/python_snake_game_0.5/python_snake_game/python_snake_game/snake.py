"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles the snake's movement,
growth, and position tracking within the game world.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake entity in the game.
    
    The snake is composed of a series of segments that move together.
    It can grow when it eats food and moves in response to user input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize a new Snake instance.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self.direction: Tuple[int, int] = (1, 0)  # Start moving right
        self.grow_pending: bool = False

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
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
        
        The head moves according to the current direction, and if growth is pending,
        a new segment is added at the tail. Otherwise, the tail segment is removed.
        """
        if not self._segments:
            return
            
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self.direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head
        self._segments.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if not self.grow_pending:
            self._segments.pop()
        else:
            self.grow_pending = False

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            new_direction: The new direction as (dx, dy) where dx and dy are -1, 0, or 1
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self.direction:
            self.direction = new_direction

    def grow(self) -> None:
        """
        Mark the snake to grow by one segment.
        
        The snake will add a new segment in the next move operation.
        """
        self.grow_pending = True

    def check_collision(self, position: Tuple[int, int]) -> bool:
        """
        Check if the given position collides with any part of the snake.
        
        Args:
            position: The position to check (x, y)
            
        Returns:
            True if the position collides with the snake, False otherwise
        """
        return position in self._segments

    def check_self_collision(self) -> bool:
        """
        Check if the snake's head has collided with any of its own segments.
        
        Returns:
            True if the snake collides with itself, False otherwise
        """
        if len(self._segments) < 2:
            return False
        return self.check_collision(self.head)

    def get_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get the pygame rectangle representation of a snake segment.
        
        Args:
            position: The (x, y) coordinates of the segment
            
        Returns:
            A pygame.Rect object representing the segment
        """
        x, y = position
        return pygame.Rect(x, y, self.segment_size, self.segment_size)