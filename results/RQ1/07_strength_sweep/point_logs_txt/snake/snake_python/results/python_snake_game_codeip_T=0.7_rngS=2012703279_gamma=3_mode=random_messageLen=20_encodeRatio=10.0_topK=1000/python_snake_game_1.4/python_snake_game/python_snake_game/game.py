"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game lifecycle.
    
    This class manages the game state, including the snake, food,
    and collision checking logic.
    """
    
    def __init__(self, width: int = 20, height: int = 20):
        """
        Initialize the game with specified dimensions.
        
        Args:
            width: Width of the game area (default: 20).
            height: Height of the game area (default: 20).
        """
        self._width = width
        self._height = height
        self._snake = Snake()
        self._food = Food(width, height)
        self._game_over = False
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        # For now, just return a simple success message
        # In a full implementation, this would contain the actual game loop
        return "Game started successfully"
    
    def update(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food generation when needed.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        food_collision, self_collision, boundary_collision = Collision.check_all_collisions(
            self._snake, self._food, self._width, self._height
        )
        
        # Handle food collision
        if food_collision:
            self._snake.grow()
            self._food.generate_food(self._snake.body)
        
        # Handle game over conditions
        if self_collision or boundary_collision:
            self._game_over = True
    
    def get_game_state(self) -> Tuple[list, Tuple[int, int], bool]:
        """
        Get the current game state.
        
        Returns:
            A tuple containing:
            - Snake body positions
            - Food position
            - Game over status
        """
        return (
            self._snake.body,
            self._food.position,
            self._game_over
        )
    
    def change_snake_direction(self, direction: Tuple[int, int]) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: New direction as (dx, dy) tuple.
        """
        self._snake.change_direction(direction)
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food = Food(self._width, self._height)
        self._game_over = False