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
    Orchestrates the game lifecycle and manages game components.
    
    This class handles the main game loop, user input processing,
    game state updates, and rendering.
    """
    
    def __init__(self, width: int = 20, height: int = 20, cell_size: int = 20):
        """
        Initialize the game with specified dimensions and cell size.
        
        Args:
            width: Width of the game grid in cells
            height: Height of the game grid in cells
            cell_size: Size of each cell in pixels
        """
        self._width = width
        self._height = height
        self._cell_size = cell_size
        
        # Initialize game components
        self._snake = Snake()
        self._food = Food(width, height)
        self._collision_checker = Collision()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Initialize pygame
        pygame.init()
        self._screen = pygame.display.set_mode(
            (width * cell_size, height * cell_size)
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
        
        Returns:
            Optional[str]: Game status message or None if successful.
        """
        running = True
        
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    self._handle_input(event.key)
            
            # Update game state
            self._update()
            
            # Render the game
            self._render()
            
            # Control game speed
            self._clock.tick(10)
        
        # Clean up pygame
        pygame.quit()
        
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        return None
    
    def _handle_input(self, key: int) -> None:
        """
        Handle keyboard input for snake direction control.
        
        Args:
            key: Pygame key code
        """
        # Map key codes to directions
        key_directions = {
            pygame.K_UP: "UP",
            pygame.K_DOWN: "DOWN",
            pygame.K_LEFT: "LEFT",
            pygame.K_RIGHT: "RIGHT"
        }
        
        if key in key_directions:
            self._snake.change_direction(key_directions[key])
    
    def _update(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision_checker.check_collision(
            self._snake, 
            self._food, 
            self._width, 
            self._height
        ):
            # Check if it's a food collision
            if self._collision_checker.check_food_collision(
                self._snake, 
                self._food
            ):
                # Grow the snake and generate new food
                self._snake.grow()
                self._food.generate_food()
                self._score += 1
            else:
                # Game over due to wall or self collision
                self._game_over = True
    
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