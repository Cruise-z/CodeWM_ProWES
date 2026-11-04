"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

from typing import Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game lifecycle.
    
    This class manages the game state, including snake movement, food generation,
    and collision detection. It also handles the game loop and determines when
    the game should end.
    """

    def __init__(self, grid_width: int = 20, grid_height: int = 20):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid.
            grid_height: Height of the game grid.
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        self._game_over = False

    def run_game(self) -> str:
        """
        Run the main game loop.
        
        This method executes the game until a game over condition is met.
        It handles snake movement, food generation, and collision checking.
        
        Returns:
            str: Status message indicating the result of the game execution.
        """
        # Game loop
        while not self._game_over:
            # Move the snake
            self._snake.move()
            
            # Check for collisions
            collision_result = self._collision.check_collision(self._snake, self._food)
            
            # Handle collision results
            if collision_result == "wall" or collision_result == "self":
                self._game_over = True
                return "Game Over: Snake collided with wall or itself"
            elif collision_result == "food":
                # Snake ate food, grow the snake and generate new food
                self._snake.grow()
                self._food.generate_food()
        
        return "Game completed successfully"

    @property
    def snake(self) -> Snake:
        """
        Get the snake instance.
        
        Returns:
            Snake: The snake object in the game.
        """
        return self._snake

    @property
    def food(self) -> Food:
        """
        Get the food instance.
        
        Returns:
            Food: The food object in the game.
        """
        return self._food

    @property
    def collision(self) -> Collision:
        """
        Get the collision detector instance.
        
        Returns:
            Collision: The collision detector object in the game.
        """
        return self._collision