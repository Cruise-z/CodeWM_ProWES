"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the game loop and manages game state.
    
    This class handles the initialization of game components, the main game loop,
    user input processing, and game state management.
    """
    
    def __init__(
        self,
        width: int = 20,
        height: int = 20,
        initial_snake_position: Tuple[int, int] = (10, 10),
        initial_food_position: Tuple[int, int] = (5, 5)
    ):
        """
        Initialize the game with specified dimensions and positions.
        
        Args:
            width: Width of the game grid.
            height: Height of the game grid.
            initial_snake_position: Starting position of the snake.
            initial_food_position: Starting position of the food.
        """
        self._width = width
        self._height = height
        self._snake = Snake(initial_snake_position)
        self._food = Food(width, height, initial_food_position)
        self._running = False
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode((width * 20, height * 20))
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
        # Game constants
        self._grid_size = 20
        self._white = (255, 255, 255)
        self._black = (0, 0, 0)
        self._green = (0, 255, 0)
        self._red = (255, 0, 0)
        
        # Generate initial food
        self._food.generate_food(self._snake.body)
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if unsuccessful.
        """
        self._running = True
        
        while self._running:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
        
        pygame.quit()
        return "Game finished successfully"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for snake direction changes.
        
        Args:
            key: The pressed key code.
        """
        if key == pygame.K_UP:
            self._snake.change_direction((0, -1))
        elif key == pygame.K_DOWN:
            self._snake.change_direction((0, 1))
        elif key == pygame.K_LEFT:
            self._snake.change_direction((-1, 0))
        elif key == pygame.K_RIGHT:
            self._snake.change_direction((1, 0))
    
    def _update(self) -> None:
        """
        Update game state including snake movement and collision checking.
        """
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
            self._running = False
    
    def _render(self) -> None:
        """
        Render the game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill(self._black)
        
        # Draw snake
        for segment in self._snake.body:
            pygame.draw.rect(
                self._screen,
                self._green,
                pygame.Rect(
                    segment[0] * self._grid_size,
                    segment[1] * self._grid_size,
                    self._grid_size,
                    self._grid_size
                )
            )
        
        # Draw food
        pygame.draw.rect(
            self._screen,
            self._red,
            pygame.Rect(
                self._food.position[0] * self._grid_size,
                self._food.position[1] * self._grid_size,
                self._grid_size,
                self._grid_size
            )
        )
        
        # Update display
        pygame.display.flip()
    
    def reset(self) -> None:
        """
        Reset the game to its initial state.
        """
        self._snake.reset()
        self._food.generate_food(self._snake.body)
        self._running = False