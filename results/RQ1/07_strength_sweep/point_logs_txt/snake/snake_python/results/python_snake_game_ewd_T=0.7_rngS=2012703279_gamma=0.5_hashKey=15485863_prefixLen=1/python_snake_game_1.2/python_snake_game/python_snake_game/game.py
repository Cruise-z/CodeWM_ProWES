"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the
interaction between the snake, food, and collision detection.
"""

import pygame
from typing import Optional, Tuple
from python_snake_game.snake import Snake
from python_snake_game.food import Food
from python_snake_game.collision import Collision


class Game:
    """
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, handles user input,
    updates game objects, and determines game outcomes.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 20, 
                 screen_width: int = 800, screen_height: int = 600):
        """
        Initialize the game with specified dimensions.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            screen_width: Width of the game window in pixels.
            screen_height: Height of the game window in pixels.
        """
        # Initialize pygame
        pygame.init()
        
        # Store game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._screen_width = screen_width
        self._screen_height = screen_height
        
        # Create game objects
        self._snake = Snake()
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
        # Setup display
        self._screen = pygame.display.set_mode((screen_width, screen_height))
        pygame.display.set_caption("Python Snake Game")
        
        # Setup clock for controlling game speed
        self._clock = pygame.time.Clock()
        
        # Game state
        self._game_over = False
        self._score = 0
        
        # Calculate cell size based on screen and grid dimensions
        self._cell_size = min(
            screen_width // grid_width,
            screen_height // grid_height
        )
        
    def _handle_input(self) -> None:
        """
        Handle user input for changing snake direction.
        """
        # Get pressed keys
        keys = pygame.key.get_pressed()
        
        # Determine new direction based on key presses
        new_direction = None
        if keys[pygame.K_UP]:
            new_direction = (0, -1)
        elif keys[pygame.K_DOWN]:
            new_direction = (0, 1)
        elif keys[pygame.K_LEFT]:
            new_direction = (-1, 0)
        elif keys[pygame.K_RIGHT]:
            new_direction = (1, 0)
            
        # Change direction if a valid key was pressed
        if new_direction:
            self._snake.change_direction(new_direction)
            
    def _update(self) -> None:
        """
        Update game state for one frame.
        """
        # Move the snake
        self._snake.move()
        
        # Check for food collision
        if self._collision.check_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 1
            
            # Generate new food
            self._food.generate_food(self._snake.get_body())
            
        # Check for any collisions
        if self._collision.check_collision(self._snake, self._food):
            self._game_over = True
            
    def _draw(self) -> None:
        """
        Draw all game elements to the screen.
        """
        # Fill screen with black background
        self._screen.fill((0, 0, 0))
        
        # Draw snake
        snake_body = self._snake.get_body()
        for segment in snake_body:
            x, y = segment
            rect = pygame.Rect(
                x * self._cell_size,
                y * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(self._screen, (0, 255, 0), rect)
            
        # Draw food
        food_pos = self._food.get_position()
        x, y = food_pos
        rect = pygame.Rect(
            x * self._cell_size,
            y * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(self._screen, (255, 0, 0), rect)
        
        # Draw score
        font = pygame.font.Font(None, 36)
        score_text = font.render(f"Score: {self._score}", True, (255, 255, 255))
        self._screen.blit(score_text, (10, 10))
        
        # Update display
        pygame.display.flip()
        
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                    
            # Handle input
            self._handle_input()
            
            # Update game state
            self._update()
            
            # Draw everything
            self._draw()
            
            # Control game speed
            self._clock.tick(10)  # 10 FPS
            
        # Clean up pygame
        pygame.quit()
        
        # Return game result
        if self._game_over:
            return f"Game Over! Final Score: {self._score}"
        return None