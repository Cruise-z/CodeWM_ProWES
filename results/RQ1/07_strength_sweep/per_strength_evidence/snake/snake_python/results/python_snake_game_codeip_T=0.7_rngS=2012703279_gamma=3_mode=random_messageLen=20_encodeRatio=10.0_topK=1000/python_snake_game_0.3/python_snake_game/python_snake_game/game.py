"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Optional, Tuple
from .snake import Snake, Direction
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game mechanics.
    
    This class manages the game state, including the snake, food, and
    collision detection, and controls the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with default grid dimensions.
        
        Args:
            grid_width: Width of the game grid in cells (default: 20).
            grid_height: Height of the game grid in cells (default: 15).
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake([(grid_width // 2, grid_height // 2)])
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False
    
    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            The Snake instance in the game.
        """
        return self._snake
    
    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            The Food instance in the game.
        """
        return self._food
    
    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            The Collision instance in the game.
        """
        return self._collision
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # For this implementation, we'll simulate a single game step
        # In a real implementation, this would contain the full game loop
        self._update_game_state()
        return None if not self._game_over else "Game Over"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for a single frame.
        
        This method handles snake movement, collision checking,
        and food consumption logic.
        """
        if self._game_over:
            return
        
        # Move the snake
        self._snake.move()
        
        # Check for wall collisions
        if self._collision.check_wall_collision(self._snake.head):
            self._game_over = True
            return
        
        # Check for self collisions
        if self._collision.check_self_collision(self._snake):
            self._game_over = True
            return
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            # Generate new food
            self._food.generate_food()
    
    def change_snake_direction(self, direction: Direction) -> None:
        """
        Change the direction of the snake.
        
        Args:
            direction: The new direction to set for the snake.
        """
        self._snake.change_direction(direction)
    
    def get_game_state(self) -> Tuple[bool, int, int, int, int]:
        """
        Get the current game state information.
        
        Returns:
            Tuple containing (game_over: bool, snake_length: int, 
            food_x: int, food_y: int, grid_width: int, grid_height: int)
        """
        return (
            self._game_over,
            len(self._snake.body),
            self._food.position[0],
            self._food.position[1],
            self._grid_width,
            self._grid_height
        )