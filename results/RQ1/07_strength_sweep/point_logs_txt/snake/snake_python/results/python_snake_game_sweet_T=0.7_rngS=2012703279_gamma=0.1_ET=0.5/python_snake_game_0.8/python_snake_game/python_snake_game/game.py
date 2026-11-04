"""
Game orchestration module for the Python Snake Game.

This module implements the main game loop and orchestrates the interaction
between the snake, food, and collision detection systems.
"""

import pygame
from typing import Optional, Tuple
from .snake import Snake, Direction
from .food import Food
from .collision import Collision


class Game:
    """
    Main game class that orchestrates the snake game logic.
    
    This class manages the game state, including the snake, food, and
    collision detection. It handles the game loop and user input.
    """
    
    def __init__(self, grid_width: int = 20, grid_height: int = 15, 
                 cell_size: int = 30, initial_snake_length: int = 3):
        """
        Initialize the game with default parameters.
        
        Args:
            grid_width: Width of the game grid in cells.
            grid_height: Height of the game grid in cells.
            cell_size: Size of each cell in pixels.
            initial_snake_length: Initial length of the snake.
        """
        # Game configuration
        self._grid_width = grid_width
        self._grid_height = grid_height
        self._cell_size = cell_size
        
        # Initialize game objects
        initial_position = [(grid_width // 2, grid_height // 2)]
        for i in range(1, initial_snake_length):
            initial_position.append((initial_position[0][0] - i, initial_position[0][1]))
            
        self._snake = Snake(initial_position)
        self._food = Food(grid_width, grid_height)
        self._collision = Collision(grid_width, grid_height)
        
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
            True if the game is over, False otherwise.
        """
        return self._game_over
    
    def run_game(self) -> Optional[str]:
        """
        Run the main game loop.
        
        Returns:
            Optional[str]: Game result status or None if successful.
        """
        # Initialize pygame
        pygame.init()
        
        # Create game window
        screen = pygame.display.set_mode(
            (self._grid_width * self._cell_size, self._grid_height * self._cell_size)
        )
        pygame.display.set_caption("Python Snake Game")
        clock = pygame.time.Clock()
        
        # Main game loop
        running = True
        while running and not self._game_over:
            # Handle events
            for event in pygame.event.get():
                if event.type == pygame.QUIT:
                    running = False
                elif event.type == pygame.KEYDOWN:
                    # Handle arrow key inputs for direction changes
                    if event.key == pygame.K_UP:
                        self._snake.change_direction(Direction.UP)
                    elif event.key == pygame.K_DOWN:
                        self._snake.change_direction(Direction.DOWN)
                    elif event.key == pygame.K_LEFT:
                        self._snake.change_direction(Direction.LEFT)
                    elif event.key == pygame.K_RIGHT:
                        self._snake.change_direction(Direction.RIGHT)
            
            # Update game state
            self._update_game_state()
            
            # Draw everything
            self._draw(screen)
            
            # Control game speed
            clock.tick(10)  # Adjust this value to control game speed
        
        # Clean up
        pygame.quit()
        
        return None if not self._game_over else "Game Over"
    
    def _update_game_state(self) -> None:
        """
        Update the game state for one frame.
        
        This method handles snake movement, collision checking, and food consumption.
        """
        if self._game_over:
            return
            
        # Move the snake
        self._snake.move()
        
        # Check for collisions
        if self._collision.check_collision(self._snake, self._food):
            # Snake ate food
            self._snake.grow()
            self._food.generate_food()
            self._score += 10
        elif self._collision.check_game_over(self._snake):
            # Game over conditions met
            self._game_over = True
    
    def _draw(self, screen: pygame.Surface) -> None:
        """
        Draw the current game state to the screen.
        
        Args:
            screen: Pygame surface to draw on.
        """
        # Fill the screen with black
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