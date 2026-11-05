"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Tuple, Optional
from .snake import Snake
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game.
    
    This class manages the game state, including the snake, food,
    and collision detection, and controls the game loop.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15):
        """
        Initialize the game with specified grid dimensions.
        
        Args:
            grid_width: Width of the game grid (default: 20)
            grid_height: Height of the game grid (default: 15)
        """
        self._grid_width = grid_width
        self._grid_height = grid_height
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Game speed (frames per second)
        self._fps = 10
        
    def run_game(self) -> str:
        """
        Run the main game loop.
        
        Returns:
            str: Game status message
        """
        # Initialize pygame
        pygame.init()
        
        # Set up display
        cell_size = 30
        screen_width = self._grid_width * cell_size
        screen_height = self._grid_height * cell_size
        screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Set up clock for controlling game speed
        clock = pygame.time.Clock()
        
        # Main game loop
        while not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    self._game_over = True
                elif event.type == pygame.KEYDOWN:
                    self._handle_keydown(event.key)
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen, cell_size)
            
            # Control game speed
            clock.tick(self._fps)
        
        # Clean up
        pygame.quit()
        
        return f"Game Over! Final Score: {self._score}"
    
    def _handle_keydown(self, key: int) -> None:
        """
        Handle keyboard input to control snake direction.
        
        Args:
            key: The pressed key
        """
        # Get current direction
        current_direction = self._snake.get_position()
        
        # Define direction changes
        direction_changes = {
            pygame.K_UP: (0, -1),
            pygame.K_DOWN: (0, 1),
            pygame.K_LEFT: (-1, 0),
            pygame.K_RIGHT: (1, 0)
        }
        
        # Update direction if valid key pressed
        if key in direction_changes:
            new_direction = direction_changes[key]
            
            # Prevent 180-degree turns
            if (new_direction[0] != -self._snake._direction[0] or 
                new_direction[1] != -self._snake._direction[1]):
                self._snake.change_direction(new_direction)
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            self._game_over = True
            return
        
        # Check if snake ate food
        if self._collision.check_collision_with_food(self._snake, self._food):
            # Grow snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food()
    
    def _draw(self, screen: pygame.Surface, cell_size: int) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on
            cell_size: Size of each grid cell in pixels
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.get_segments():
            x, y = segment
            pygame.draw.rect(
                screen,
                (0, 255, 0),  # Green color
                (x * cell_size, y * cell_size, cell_size, cell_size)
            )
        
        # Draw food
        food_x, food_y = self._food.get_position()
        pygame.draw.rect(
            screen,
            (255, 0, 0),  # Red color
            (food_x * cell_size, food_y * cell_size, cell_size, cell_size)
        )
        
        # Update display
        pygame.display.flip()