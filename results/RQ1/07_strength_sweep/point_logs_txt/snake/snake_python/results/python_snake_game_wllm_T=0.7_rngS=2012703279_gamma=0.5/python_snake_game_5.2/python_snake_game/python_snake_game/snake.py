"""
Snake entity implementation for the Python Snake Game.

This module contains the Snake class which handles snake movement,
growth, and direction management.
"""

from typing import Tuple, List
import pygame


class Snake:
    """Represents the snake entity in the game."""

    def __init__(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Initialize the snake with a starting position.

        Args:
            initial_position: The initial position of the snake's head (x, y)
        """
        self._body: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._growth_pending: int = 0
        self._segment_size: int = 20

    @property
    def body(self) -> List[Tuple[int, int]]:
        """
        Get the current body positions of the snake.

        Returns:
            List of (x, y) tuples representing the snake's body segments
        """
        return self._body.copy()

    @property
    def head(self) -> Tuple[int, int]:
        """
        Get the current head position of the snake.

        Returns:
            The (x, y) coordinates of the snake's head
        """
        return self._body[0]

    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the snake's body by adding a new head segment and removing the tail
        unless growth is pending.
        """
        # Calculate new head position based on current direction
        head_x, head_y = self._body[0]
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head
        self._body.insert(0, new_head)
        
        # Remove tail if no growth is pending
        if self._growth_pending > 0:
            self._growth_pending -= 1
        else:
            self._body.pop()

    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the snake's movement direction.
        
        Prevents 180-degree turns (can't reverse directly into itself).

        Args:
            new_direction: New direction as (dx, dy) tuple
        """
        # Prevent 180-degree turns
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._direction = new_direction

    def grow(self) -> None:
        """
        Increase the snake's size by one segment.
        
        The growth occurs at the next move call.
        """
        self._growth_pending += 1

    def check_collision(self, position: Tuple[int, int], ignore_tail: bool = False) -> bool:
        """
        Check if a given position collides with the snake's body.

        Args:
            position: Position to check (x, y)
            ignore_tail: If True, don't count the tail segment in collision checks
            
        Returns:
            True if collision detected, False otherwise
        """
        # Check collision with snake's body (excluding head)
        body_segments = self._body[1:] if ignore_tail else self._body
        
        return position in body_segments

    def get_segment_size(self) -> int:
        """
        Get the size of each snake segment.

        Returns:
            Segment size in pixels
        """
        return self._segment_size

    def reset(self, initial_position: Tuple[int, int] = (100, 100)) -> None:
        """
        Reset the snake to its initial state.

        Args:
            initial_position: The initial position of the snake's head (x, y)
        """
        self._body = [initial_position]
        self._direction = (1, 0)
        self._growth_pending = 0