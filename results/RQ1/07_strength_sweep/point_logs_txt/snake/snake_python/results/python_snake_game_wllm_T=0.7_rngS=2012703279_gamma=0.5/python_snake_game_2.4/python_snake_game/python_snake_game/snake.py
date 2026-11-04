"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and position tracking.
"""

from typing import List, Tuple
import pygame


class Snake:
    """
    Represents the snake in the game.
    
    The snake is composed of multiple segments and moves in a grid-based
    environment. It can grow when it eats food and moves according to
    player input.
    """

    def __init__(self, initial_position: Tuple[int, int], segment_size: int = 20) -> None:
        """
        Initialize the snake with an initial position.
        
        Args:
            initial_position: The starting position of the snake (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self.segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the position of the snake's head.
        
        Returns:
            The coordinates of the snake's head (x, y)
        """
        return self._segments[0]

    @property
    def segments(self) -> List[Tuple[int, int]]:
        """
        Get all segments of the snake.
        
        Returns:
            A list of coordinates representing each segment of the snake
        """
        return self._segments.copy()

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the positions of all segments based on the current direction.
        The head moves, and all other segments follow the previous segment's
        position.
        """
        # Update direction
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self.head
        dx, dy = self._direction
        new_head = (head_x + dx * self.segment_size, head_y + dy * self.segment_size)
        
        # Add new head position
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless growing)
        self._segments.pop()

    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        The snake grows when it eats food. This method adds a new segment
        at the position of the current tail.
        """
        # Get the position of the last segment (tail)
        tail = self._segments[-1]
        
        # Add a new segment at the tail position
        self._segments.append(tail)

    def change_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: The new direction as (dx, dy) where:
                - (1, 0) represents moving right
                - (-1, 0) represents moving left
                - (0, 1) represents moving down
                - (0, -1) represents moving up
        """
        # Prevent 180-degree turns
        if (direction[0] * -1, direction[1] * -1) != self._direction:
            self._next_direction = direction

    def check_collision_with_self(self) -> bool:
        """
        Check if the snake has collided with itself.
        
        Returns:
            True if the snake's head collides with any of its body segments,
            False otherwise
        """
        head = self.head
        # Check if head collides with any segment except the head itself
        for i, segment in enumerate(self._segments):
            if i > 0 and head == segment:
                return True
        return False

    def get_rect(self, position: Tuple[int, int]) -> pygame.Rect:
        """
        Get the pygame rectangle representation of a segment.
        
        Args:
            position: The position of the segment (x, y)
            
        Returns:
            A pygame.Rect object representing the segment
        """
        x, y = position
        return pygame.Rect(x, y, self.segment_size, self.segment_size)