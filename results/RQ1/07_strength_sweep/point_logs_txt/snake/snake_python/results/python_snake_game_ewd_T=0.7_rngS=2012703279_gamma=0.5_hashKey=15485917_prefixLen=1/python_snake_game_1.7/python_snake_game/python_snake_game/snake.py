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
            initial_position: The starting position of the snake's head (x, y)
            segment_size: The size of each snake segment in pixels
        """
        self._segment_size = segment_size
        self._segments: List[Tuple[int, int]] = [initial_position]
        self._direction: Tuple[int, int] = (1, 0)  # Start moving right
        self._next_direction: Tuple[int, int] = (1, 0)
        
    def move(self) -> None:
        """
        Move the snake one step in its current direction.
        
        Updates the position of each segment based on the direction.
        The head moves according to the current direction, and each
        subsequent segment follows the previous one.
        """
        # Update direction to next direction
        self._direction = self._next_direction
        
        # Calculate new head position
        head_x, head_y = self._segments[0]
        dx, dy = self._direction
        new_head = (head_x + dx * self._segment_size, head_y + dy * self._segment_size)
        
        # Add new head position to beginning of segments list
        self._segments.insert(0, new_head)
        
        # Remove tail segment (unless snake is growing)
        # This will be handled by the grow method when appropriate
        
    def grow(self) -> None:
        """
        Grow the snake by adding a new segment at the tail.
        
        This method should be called when the snake eats food.
        The snake will keep its current length until this method is called.
        """
        # Just add a new segment at the end - the tail will be removed during normal movement
        # unless we explicitly want to grow
        tail = self._segments[-1]
        self._segments.append(tail)
        
    def change_direction(self, new_direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Prevents the snake from reversing into itself.
        
        Args:
            new_direction: New direction as (dx, dy) tuple where:
                          (-1, 0) = left, (1, 0) = right, (0, -1) = up, (0, 1) = down
        """
        # Prevent 180-degree turns (can't reverse into itself)
        if (new_direction[0] * -1, new_direction[1] * -1) != self._direction:
            self._next_direction = new_direction
            
    def get_head_position(self) -> Tuple[int, int]:
        """
        Get the current position of the snake's head.
        
        Returns:
            Position of the snake's head as (x, y) tuple
        """
        return self._segments[0]
        
    def get_segments(self) -> List[Tuple[int, int]]:
        """
        Get all positions of the snake's segments.
        
        Returns:
            List of segment positions as (x, y) tuples
        """
        return self._segments.copy()
        
    def reset(self, initial_position: Tuple[int, int]) -> None:
        """
        Reset the snake to its initial state.
        
        Args:
            initial_position: The starting position of the snake's head (x, y)
        """
        self._segments = [initial_position]
        self._direction = (1, 0)
        self._next_direction = (1, 0)