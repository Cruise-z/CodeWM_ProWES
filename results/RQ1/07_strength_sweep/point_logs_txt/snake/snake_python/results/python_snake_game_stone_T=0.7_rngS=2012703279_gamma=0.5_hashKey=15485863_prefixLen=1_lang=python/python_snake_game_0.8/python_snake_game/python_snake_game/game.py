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
    Main game class that orchestrates the Snake Game lifecycle.
    
    This class manages the game state, including the snake, food,
    and collision detection, and controls the game loop.
    """
    
    def __init__(self, width: int = 20, height: int = 15, cell_size: int = 30):
        """
        Initialize the game with specified dimensions and cell size.
        
        Args:
            width: Number of cells horizontally in the game grid.
            height: Number of cells vertically in the game grid.
            cell_size: Size of each cell in pixels.
        """
        self._width = width
        self._height = height
        self._cell_size = cell_size
        
        # Initialize game objects
        self._snake = Snake()
        self._food = Food(width, height)
        self._food.generate_food(self._snake.body)
        
        # Game state
        self._game_over = False
        self._score = 0
        
    @property
    def score(self) -> int:
        """
        Get the current score.
        
        Returns:
            Current score value.
        """
        return self._score
    
    @property
    def game_over(self) -> bool:
        """
        Check if the game is over.
        
        Returns:
            True if game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            None if successful, error message string if failed.
        """
        try:
            # Initialize pygame
            pygame.init()
            
            # Set up display
            screen = pygame.display.set_mode(
                (self._width * self._cell_size, self._height * self._cell_size)
            )
            pygame.display.set_caption("Python Snake Game")
            
            # Set up clock for consistent frame rate
            clock = pygame.time.Clock()
            
            # Main game loop
            running = True
            while running and not self._game_over:
                # Handle events
                for event in pygame.event.get():
                    if event.type == pygame.QUIT:
                        running = False
                    elif event.type == pygame.KEYDOWN:
                        # Handle direction changes
                        if event.key == pygame.K_UP:
                            self._snake.change_direction("UP")
                        elif event.key == pygame.K_DOWN:
                            self._snake.change_direction("DOWN")
                        elif event.key == pygame.K_LEFT:
                            self._snake.change_direction("LEFT")
                        elif event.key == pygame.K_RIGHT:
                            self._snake.change_direction("RIGHT")
                
                # Update game state
                self._update_game_state()
                
                # Draw everything
                self._draw(screen)
                
                # Control game speed
                clock.tick(10)  # 10 FPS
                
            # Clean up
            pygame.quit()
            
            return None
            
        except Exception as e:
            return f"Error during game execution: {str(e)}"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking,
        and food consumption logic.
        """
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if Collision.check_collision(
            self._snake, 
            self._food, 
            self._width, 
            self._height
        ):
            self._game_over = True
            return
        
        # Check if snake ate the food
        if Collision.check_snake_food_collision(self._snake, self._food):
            # Grow the snake
            self._snake.grow()
            
            # Increase score
            self._score += 10
            
            # Generate new food
            self._food.generate_food(self._snake.body)
    
    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill screen with black
        screen.fill((0, 0, 0))
        
        # Draw snake
        for segment in self._snake.body:
            rect = pygame.Rect(
                segment[0] * self._cell_size,
                segment[1] * self._cell_size,
                self._cell_size,
                self._cell_size
            )
            pygame.draw.rect(screen, (0, 255, 0), rect)
        
        # Draw food
        food_rect = pygame.Rect(
            self._food.position[0] * self._cell_size,
            self._food.position[1] * self._cell_size,
            self._cell_size,
            self._cell_size
        )
        pygame.draw.rect(screen, (255, 0, 0), food_rect)
        
        # Update display
        pygame.display.flip()