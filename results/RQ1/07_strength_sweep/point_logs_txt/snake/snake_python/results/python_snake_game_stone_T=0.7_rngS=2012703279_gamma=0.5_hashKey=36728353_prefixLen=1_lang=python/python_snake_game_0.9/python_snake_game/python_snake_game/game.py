"""
Game orchestration module for the Python Snake Game.

This module handles the overall game lifecycle, including initializing
game components, managing the game loop, and handling user input.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Orchestrates the overall game flow and state management.
    
    This class manages the game loop, user input handling, and coordination
    between game entities like Snake, Food, and Collision detection.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30, game_speed: int = 10):
        """
        Initialize the game with specified parameters.
        
        Args:
            grid_width: Number of cells horizontally in the game grid
            grid_height: Number of cells vertically in the game grid
            cell_size: Size of each cell in pixels
            game_speed: Speed of the game loop (frames per second)
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        self._game_speed = game_speed
        
        # Game state
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (grid_width * cell_size, grid_height * cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        self._clock = pygame.time.Clock()
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value
        """
        return self._score
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Handles user input, updates game state, and renders the game.
        
        Returns:
            Optional[str]: Game over message or None if successful.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(self._game_speed)
        
        # Cleanup
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        
        return None
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input for changing snake direction.
        
        Args:
            key: The pressed key code
        """
        if key == pygame.K_UP:
            self._snake.change_direction("UP")
        elif key == pygame.K_DOWN:
            self._snake.change_direction("DOWN")
        elif key == pygame.K_LEFT:
            self._snake.change_direction("LEFT")
        elif key == pygame.K_RIGHT:
            self._snake.change_direction("RIGHT")
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        
        This includes moving the snake, checking for collisions,
        and handling food consumption.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if (Collision.check_wall_collision(self._snake, self._grid_width, self._grid_height) or
            Collision.check_self_collision(self._snake)):
            self._game_over = True
            return
        
        # Check for food collision
        if Collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
    
    def _render(self) -> None:
        """
        Render the current game state to the screen.
        """
        # Fill the screen with black
        self._screen.fill((0, 0, 0))
        
        # Draw the snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
        
        # Draw the food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), food_rect)
        
        # Update the display
        pygame.display.flip()